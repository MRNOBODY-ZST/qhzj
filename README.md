# 启航智教教育平台

## I. 项目结构

后端架构: [qhzj](https://github.com/MRNOBODY-ZST/qhzj)

1. SpringBoot ( API Interface )
2. Spring Security ( Authentication )
3. Spring Session ( Session Applications )
4. Spring Web ( API Development )
5. Gradle ( Project Build )
6. MyBatis-Plus ( DataBase Connection and CURD )

前端架构: [qhzj-frontend](https://github.com/MRNOBODY-ZST/qhzj-frontend)

1. Node.js ( Dependency and Package Management )
2. Vue.js ( Front End Page Rendering )
3. TailwindCSS ( JavaScript and CSS Component Library )
4. Nginx ( Web Page Server )
5. Axios ( JavaScript Library for Async API Development )
6. Piana ( Frontend Data Localization Tool)
7. Vis-Network ( Knowledge Graph )

数据库: [qhzj-sql](https://github.com/MRNOBODY-ZST/qhzj-sql)
1. MySQL ( Relational Database )
2. MongoDB ( JSON[BSON] Format Database with High Performance )
3. Redis ( Fast Cache Database )

## II. 如何搭建开发环境
本项目开发环境基于Linux系统Ubuntu 24.04 LTS版本
### 1. 在Windows上开发要做的先前准备工作
打开设置，搜索Windows功能（打开启用或者关闭Windows功能），并勾选Hyper-V，

打开Windows Terminal( PowerShell )，运行以下命令
```powershell
wsl --install
wsl --list --online
```
如网络正常及Windows环境正常，则控制台则会输出类似以下内容
```console
PS C:\Users\*\> wsl --list --online
以下是可安装的有效分发的列表。
使用 'wsl.exe --install <Distro>' 安装。

NAME                            FRIENDLY NAME
Ubuntu                          Ubuntu
Debian                          Debian GNU/Linux
kali-linux                      Kali Linux Rolling
Ubuntu-18.04                    Ubuntu 18.04 LTS
Ubuntu-20.04                    Ubuntu 20.04 LTS
Ubuntu-22.04                    Ubuntu 22.04 LTS
Ubuntu-24.04                    Ubuntu 24.04 LTS
OracleLinux_7_9                 Oracle Linux 7.9
OracleLinux_8_7                 Oracle Linux 8.7
OracleLinux_9_1                 Oracle Linux 9.1
openSUSE-Leap-15.6              openSUSE Leap 15.6
SUSE-Linux-Enterprise-15-SP5    SUSE Linux Enterprise 15 SP5
SUSE-Linux-Enterprise-15-SP6    SUSE Linux Enterprise 15 SP6
openSUSE-Tumbleweed             openSUSE Tumbleweed
```
则可继续运行以下代码，如未显示，请自行检查Windows代理设置，网络设置及DNS设置

推荐DNS服务器：
1. 223.5.5.5 (Main)
2. 223.6.6.6 (Backup)
```powershell
wsl --install -d Ubuntu-24.04
```
在进度条结束后，自行设置UNIX系统名和密码，密码在之后的安装中会用到

### 2. Linux部分
> 新版Ubuntu 24.04 LTS自带了很多更新过的运行环境，比如最新的Python3.12、Vim等，
> 但还是有很多运行环境需要我们手动安装

#### a. 更新软件包
登录进入Ubuntu 24.04 LTS的Console之后，我们先要更新一下系统自带的软件包们
```Shell
sudo apt update && sudo apt upgrade
```
系统会让你输入刚刚设置过的用户名和密码，如果密码正确，你就会暂时获得一会的Root用户的权限

在命令执行结束时，系统会让你二次确认

此时系统会输出：
```Console
hades@Hades-Server:~$ sudo apt update && sudo apt upgrade
[sudo] password for hades:
Hit:1 https://mirrors.aliyun.com/docker-ce/linux/ubuntu noble InRelease
Hit:2 http://archive.ubuntu.com/ubuntu noble InRelease
Hit:3 http://security.ubuntu.com/ubuntu noble-security InRelease
Get:4 http://archive.ubuntu.com/ubuntu noble-updates InRelease [126 kB]
Hit:5 http://archive.ubuntu.com/ubuntu noble-backports InRelease
Fetched 126 kB in 2s (59.7 kB/s)
Reading package lists... Done
Building dependency tree... Done
Reading state information... Done
4 packages can be upgraded. Run 'apt list --upgradable' to see them.
Reading package lists... Done
Building dependency tree... Done
Reading state information... Done
Calculating upgrade... Done
The following upgrades have been deferred due to phasing:
  python3-distupgrade ubuntu-release-upgrader-core
The following packages will be upgraded:
  ubuntu-pro-client ubuntu-pro-client-l10n
2 upgraded, 0 newly installed, 0 to remove and 2 not upgraded.
Need to get 260 kB of archives.
After this operation, 182 kB of additional disk space will be used.
Do you want to continue? [Y/n] Y
Get:1 http://archive.ubuntu.com/ubuntu noble-updates/main amd64 ubuntu-pro-client-l10n amd64 34~24.04 [18.4 kB]
Get:2 http://archive.ubuntu.com/ubuntu noble-updates/main amd64 ubuntu-pro-client amd64 34~24.04 [241 kB]
Fetched 260 kB in 2s (127 kB/s)
(Reading database ... 54055 files and directories currently installed.)
Preparing to unpack .../ubuntu-pro-client-l10n_34~24.04_amd64.deb ...
Unpacking ubuntu-pro-client-l10n (34~24.04) over (31.2.3) ...
Preparing to unpack .../ubuntu-pro-client_34~24.04_amd64.deb ...
Unpacking ubuntu-pro-client (34~24.04) over (31.2.3) ...
Setting up ubuntu-pro-client (34~24.04) ...
Installing new version of config file /etc/apparmor.d/ubuntu_pro_apt_news ...
Installing new version of config file /etc/apt/apt.conf.d/20apt-esm-hook.conf ...
Setting up ubuntu-pro-client-l10n (34~24.04) ...
Processing triggers for man-db (2.12.0-4build2) ...
hades@Hades-Server:~$
```
若输出类似内容
则表示软件包升级成功

#### b. 设置Git
由于本次项目使用私有化GitHub仓库，在执行

~~~Shell
git clone url
~~~

时会需要输入GitHub的账户信息
我们需要在自己的GitHub账户页面上上传本机的SSH Key
首先，生成SSH Key

```Shell
cd
ssh-keygen -t ed25519 -C "your_email@example.com"
git config --global user.name "your_name"
git config --global user.email "your_email@example.com"
```

在"your_email@example.com"中输入自己注册GitHub时使用的电子邮箱
在your_name中输入GitHub昵称/真实姓名

在之后的提示里一路Enter就行了，使用默认保存位置就好

终端输出如下（root用户）：
```Console
root@Hades-Server:~# ssh-keygen -t ed25519 -C "your_email@example.com"
Generating public/private ed25519 key pair.
Enter file in which to save the key (/root/.ssh/id_ed25519):
Enter passphrase (empty for no passphrase):
Enter same passphrase again:
Your identification has been saved in /root/.ssh/id_ed25519
Your public key has been saved in /root/.ssh/id_ed25519.pub
The key fingerprint is:
SHA256:xxxxxxxxxxxxxxxx+xxxxxxxxxxx/xxxxxxxxxxxxxx your_email@example.com
The key's randomart image is:
+--[ED25519 256]--+
|         xxx...  |
|         xxxxx.. |
|      x xxxxxxx  |
|       x xx xxxx |
|        x xxxxx  |
|       x xx xxx  |
|        x  X xxx |
|         xx x    |
|           x     |
+----[SHA256]-----+
root@Hades-Server:~#
```

记住在第二行输出中的地址，接下来用得到

`Enter file in which to save the key (/root/.ssh/id_ed25519):`

执行如下指令：

首先使我们刚刚生成的SSH Key生效
```Shell
ssh-add ~/.ssh/id_ed25519
```

其次输出公钥

```Shell
cat ~/.ssh/id_ed25519.pub
```
终端会输出你刚刚生成的SSH Key，我们需要复制输出的所有内容

也就是两个Prompt之间的东西

```Console
root@Hades-Server:~# cat /root/.ssh/id_ed25519
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIDXrlMZPqhacrM/+LxQyZG2yxT0I/cFdXYsiPM+VmPvQ zstbmw@163.com
root@Hades-Server:~#
```

打开[GitHub SSH Key管理页面](https://github.com/settings/keys)

点击**添加SSH密钥**，自己给自己的密钥取个名，比如说“...设备的SSH密钥”，并把刚刚复制的密钥输入进下面的大框框中

点击确定，之后可能会有几步验证操作，根据提示进行即可

**测试一下设置是否成功**
执行如下命令
```Shell
git clone git@github.com:MRNOBODY-ZST/qhzj-sql.git
```
在`Are you sure you want to continue connecting (yes/no/[fingerprint])? `时
输入yes

终端输出如下
```Console
root@Hades-Server:~# git clone git@github.com:MRNOBODY-ZST/qhzj-sql.git
Cloning into 'qhzj-sql'...
The authenticity of host 'github.com (20.205.243.166)' can't be established.
ED25519 key fingerprint is SHA256:+DiY3wvvV6TuJJhbpZisF/zLDA0zPMSvHdkr4UvCOqU.
This key is not known by any other names.
Are you sure you want to continue connecting (yes/no/[fingerprint])? yes
Warning: Permanently added 'github.com' (ED25519) to the list of known hosts.
remote: Enumerating objects: 7, done.
remote: Counting objects: 100% (7/7), done.
remote: Compressing objects: 100% (7/7), done.
remote: Total 7 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
Receiving objects: 100% (7/7), 15.10 KiB | 7.55 MiB/s, done.
Resolving deltas: 100% (1/1), done.
root@Hades-Server:~#
```
如出现done字样，则上述设置成功

至此Git设置结束

#### c. 安装MySQL并导入数据库
继续运行以下代码
```Bash
sudo apt install -y mysql-server
```
系统会自动设置开机自启并配置MySQL的root用户

在看到Trigger配置成功后即可使用MySQL

现在，我们需要导入开发环境的SQL数据库

首先，切换到root用户，Ubuntu中apt安装的MySQL默认root用户在使用localhost登陆时无需密码
```Shell
sudo su
```
输入密码后则可切换到root用户

再次输入以下指令
```Shell
git clone https://github.com/MRNOBODY-ZST/qhzj-sql
cd
cd qhzj-sql
mysql
```


