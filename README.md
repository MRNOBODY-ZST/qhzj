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

```ps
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

```ps
wsl --install -d Ubuntu-24.04
```

在进度条结束后，自行设置UNIX系统名和密码，密码在之后的安装中会用到

### 2. Linux部分

> 新版Ubuntu 24.04 LTS自带了很多更新过的运行环境，比如最新的Python3.12、Vim等，
> 但还是有很多运行环境需要我们手动安装

#### a. 更新软件包

登录进入Ubuntu 24.04 LTS的Console之后，我们先要更新一下系统自带的软件包们

```bash
sudo apt update && sudo apt upgrade
```

系统会让你输入刚刚设置过的用户名和密码，如果密码正确，你就会暂时获得一会的Root用户的权限

在命令执行结束时，系统会让你二次确认

此时系统会输出：

```console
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

```bash
git clone url
```

时会需要输入GitHub的账户信息
我们需要在自己的GitHub账户页面上上传本机的SSH Key
首先，生成SSH Key

```bash
cd
ssh-keygen -t ed25519 -C "your_email@example.com"
```

在"your_email@example.com"中输入自己注册GitHub时使用的电子邮箱

在之后的提示里一路Enter就行了，使用默认保存位置就好

终端输出如下（root用户）：

```console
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

```bash
ssh-agent bash
ssh-add ~/.ssh/id_ed25519
```

其次输出公钥

```bash
cat ~/.ssh/id_ed25519.pub
```

终端会输出你刚刚生成的SSH Key，我们需要复制输出的所有内容

也就是两个Prompt之间的东西

```console
root@Hades-Server:~# cat /root/.ssh/id_ed25519
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIDXrlMZPqhacrM/+LxQyZG2yxT0I/cFdXYsiPM+VmPvQ zstbmw@163.com
root@Hades-Server:~#
```

配置Git Email和Username

```bash
git config --global user.name "your_name"
git config --global user.email "your_email@example.com"
```

username和email请分别填写GitHub的昵称和注册时的邮箱

打开[GitHub SSH Key管理页面](https://github.com/settings/keys)

点击**添加SSH密钥**，自己给自己的密钥取个名，比如说“...设备的SSH密钥”，并把刚刚复制的密钥输入进下面的大框框中

点击确定，之后可能会有几步验证操作，根据提示进行即可

**测试一下设置是否成功**
执行如下命令

```bash
git clone git@github.com:MRNOBODY-ZST/qhzj-sql.git
```

在`Are you sure you want to continue connecting (yes/no/[fingerprint])? `时
输入yes

终端输出如下

```console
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

---

### 数据库安装前言：
本项目使用MySQL、MongoDB、Redis数据库，目前一共有三种部署/连接方式

- 本地部署：在本地安装MySQL、MongoDB、Redis，并在
  ```
  src\main\resources\application.yml
  ```
  文件中配置好各个数据库的连接信息
  - 此方法没有限制。

- 基于zerotier的云连接：使用zerotier连接位于远程服务器上的MySQL、MongoDB、Redis。在windows上安装zerotier客户端并且加入
  ```
  fada62b015d46e80
  ```
  该网络，后更新application.yml文件，将多个数据库的url以及host对应部分改为
  ```
   10.147.17.36 
  ```
  - 此方法只需要你的电脑保持连接zerotier服务，或者说确保网络可用即可。

- 基于路由端口转发的云链接：使用路由器的端口转发功能将本地的MySQL、MongoDB、Redis端口转发到远程终端上。
  - mysql：在cmd/powershell上输入 
    ~~~ps
    mysql -h 10.106.59.11 -P3306 -uqhzj_mysql -ppassword
    ~~~
  - 此方法只适用于你的终端在ismu网络下或者使用学校提供的WepVpn进行连接，无法在寝室网络下连接。
  - 此方法目前只开放了mysql，后续可能会开放mongo与redis以及minio。



接下来将重点介绍本地部署的具体步骤

---

#### c. 安装MySQL并导入数据库

继续运行以下代码

```bash
sudo apt install -y mysql-server
```

系统会自动设置开机自启并配置MySQL的root用户

在看到Trigger配置成功后即可使用MySQL

现在，我们需要导入开发环境的SQL数据库

首先，切换到root用户，Ubuntu中apt安装的MySQL默认root用户在使用localhost登陆时无需密码

```bash
sudo su
```

输入密码后则可切换到root用户

再次输入以下指令

```bash
cd
git clone git@github.com:MRNOBODY-ZST/qhzj-sql.git
cd qhzj-sql
mysql
```

进入MySQL终端后，首先创建qhzj_mysql用户与数据库

```mysql
CREATE DATABASE qhzj_mysql;
CREATE USER 'qhzj_mysql'@'%' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON qhzj_mysql.* TO 'qhzj_mysql'@'%';
FLUSH PRIVILEGES;
```

最后刷新权限，用户权限立即生效

然后继续在MySQL终端中执行以下命令

```mysql
USE qhzj_mysql;
SOURCE qhzj_mysql.sql;
```

此时数据库导入成功，可自行Ctrl+D退出MySQL终端

#### d. 安装Redis

继续运行以下代码

```bash
sudo apt install -y redis-server
```

系统会自动设置开机自启并配置Redis的root用户

然后为Redis设置用户密码

```bash
sudo vim /etc/redis/redis.conf
```

打开Redis配置文件设置密码

使用上下键翻页

找到`# requirepass foobared`，取消注释并将其修改为`requirepass your_password`

密码可自定，但请牢记，之后会用到

修改完成后，按`Esc`键，输入`:wq`保存并退出

#### e. 安装MongoDB

继续运行以下代码

导入公钥
从终端安装 gnupg 和 curl（如果尚未安装）：

```bash
sudo apt-get install gnupg curl
```
导入 MongoDB 公共 GPG 密钥，为了之后能直接在apt里安装MongoDB

```bash
curl -fsSL https://www.mongodb.org/static/pgp/server-8.0.asc | \
   sudo gpg -o /usr/share/keyrings/mongodb-server-8.0.gpg \
   --dearmor
```

创建列表文件

```bash
echo "deb [ arch=amd64,arm64 signed-by=/usr/share/keyrings/mongodb-server-8.0.gpg ] https://repo.mongodb.org/apt/ubuntu noble/mongodb-org/8.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-8.0.list
```

更新一下apt源，导入MongoDB包所在的地址

```bash
sudo apt-get update
```

安装 MongoDB Community Server

```bash
sudo apt-get install -y mongodb-org
```

在安装过程中会创建数据目录 /var/lib/mongodb 和日志目录 /var/log/mongodb。

系统会自动配置MongoDB的触发器并运行

让我们为MongoDB也设置一个用户和密码

首先，切换到root用户

```bash
sudo su
```

然后进入MongoDB终端

```bash
mongosh
```

若访问失败，则可能是mongodb用户没有对/var/lib/mongodb目录的访问权限

则需运行：

```bash
sudo mongod --repair --config /etc/mongod.conf
sudo chown -R mongodb:mongodb /var/lib/mongodb
sudo chown mongodb:mongodb /tmp/mongodb-27017.sock
sudo systemctl restart mongod
mongosh
```

在MongoDB终端中，我们首先创建一个数据库

```mongo
use qhzj_mongo
```

然后创建一个用户

```mongo
db.createUser({user:"qhzj_mongo",pwd:"password",roles:[{role : "readWrite",db : "qhzj_mongo"}]});
```

密码规则同上

往`qhzj_mongo`数据库中添加一条记录，使数据库生效

```mongo
db.qhzj_mongo.insertOne({"test":"test"})
```

修改MongoDB配置，使密码设置生效

```bash
sudo vim /etc/mongod.conf
```

找到security，取消注释，修改为如下所示

```conf
security:
  authorization: enabled
```

保存并退出后，重启数据库

```bash
sudo systemctl restart mongod
```

至此，所有数据库相关配置搭建完成

#### f. 安装Java

Java是SpringBoot的运行环境，Java使用跨平台的JVM虚拟机，使同一程序可以在不同的操作系统上运行而不用修改代码

Java的发行版有很多钟，我们这里使用Oracle Java 22

开发Java程序需要Java Development Kit (JDK)，而运行Java程序则只需要Java Runtime Environment (JRE)

下面，我们来安装JDK21 LTS

```bash
wget https://download.oracle.com/java/21/latest/jdk-21_linux-x64_bin.deb
sudo apt install -y ./jdk-21_linux-x64_bin.deb
```

软件包会自动将Java的环境变量配置到系统中，并设置触发器

```console
fries@Hades:~$ wget https://download.oracle.com/java/21/latest/jdk-21_linux-x64_bin.deb
--2024-09-23 16:34:55--  https://download.oracle.com/java/21/latest/jdk-21_linux-x64_bin.deb
Resolving download.oracle.com (download.oracle.com)... 23.45.136.96
Connecting to download.oracle.com (download.oracle.com)|23.45.136.96|:443... connected.
HTTP request sent, awaiting response... 200 OK
Length: 167964180 (160M) [text/plain]
Saving to: ‘jdk-21_linux-x64_bin.deb’

jdk-21_linux-x64_bin.deb    100%[===========================================>] 160.18M  13.3MB/s    in 13s

2024-09-23 16:35:08 (12.3 MB/s) - ‘jdk-21_linux-x64_bin.deb’ saved [167964180/167964180]

fries@Hades:~$ sudo apt install -y ./jdk-21_linux-x64_bin.deb
Reading package lists... Done
Building dependency tree... Done
Reading state information... Done
Note, selecting 'jdk-21' instead of './jdk-21_linux-x64_bin.deb'
The following NEW packages will be installed:
  jdk-21
0 upgraded, 1 newly installed, 0 to remove and 70 not upgraded.
Need to get 0 B/168 MB of archives.
After this operation, 348 MB of additional disk space will be used.
Get:1 /home/fries/jdk-21_linux-x64_bin.deb jdk-21 amd64 21.0.4-ga [168 MB]
Selecting previously unselected package jdk-21.
(Reading database ... 41779 files and directories currently installed.)
Preparing to unpack .../fries/jdk-21_linux-x64_bin.deb ...
Unpacking jdk-21 (21.0.4-ga) ...
Setting up jdk-21 (21.0.4-ga) ...
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jar to provide /usr/bin/jar (jar) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jarsigner to provide /usr/bin/jarsigner (jarsigner) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/java to provide /usr/bin/java (java) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/javac to provide /usr/bin/javac (javac) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/javadoc to provide /usr/bin/javadoc (javadoc) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/javap to provide /usr/bin/javap (javap) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jcmd to provide /usr/bin/jcmd (jcmd) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jconsole to provide /usr/bin/jconsole (jconsole) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jdb to provide /usr/bin/jdb (jdb) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jdeprscan to provide /usr/bin/jdeprscan (jdeprscan) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jdeps to provide /usr/bin/jdeps (jdeps) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jfr to provide /usr/bin/jfr (jfr) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jhsdb to provide /usr/bin/jhsdb (jhsdb) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jimage to provide /usr/bin/jimage (jimage) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jinfo to provide /usr/bin/jinfo (jinfo) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jlink to provide /usr/bin/jlink (jlink) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jmap to provide /usr/bin/jmap (jmap) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jmod to provide /usr/bin/jmod (jmod) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jpackage to provide /usr/bin/jpackage (jpackage) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jps to provide /usr/bin/jps (jps) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jrunscript to provide /usr/bin/jrunscript (jrunscript) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jshell to provide /usr/bin/jshell (jshell) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jstack to provide /usr/bin/jstack (jstack) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jstat to provide /usr/bin/jstat (jstat) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jstatd to provide /usr/bin/jstatd (jstatd) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/jwebserver to provide /usr/bin/jwebserver (jwebserver) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/keytool to provide /usr/bin/keytool (keytool) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/rmiregistry to provide /usr/bin/rmiregistry (rmiregistry) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/bin/serialver to provide /usr/bin/serialver (serialver) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64 to provide /usr/java/jdk-21-oracle-x64 (java_jdk_21_oracle) in auto mode
update-alternatives: using /usr/lib/jvm/jdk-21.0.4-oracle-x64/lib/jexec to provide /usr/bin/jexec (jexec) in auto mode
N: Download is performed unsandboxed as root as file '/home/fries/jdk-21_linux-x64_bin.deb' couldn't be accessed by user '_apt'. - pkgAcquire::Run (13: Permission denied)
```

安装完成后，我们需要检查Java是否安装成功

```bash
java -version
```

若输出如下内容，则Java安装成功

```console
fries@Hades:~$ java -version
java version "21.0.4" 2024-07-16 LTS
Java(TM) SE Runtime Environment (build 21.0.4+8-LTS-274)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.4+8-LTS-274, mixed mode, sharing)
fries@Hades:~$
```

至此，Java安装完成

#### g. 安装Gradle

Gradle是一个基于Apache Ant和Apache Maven概念的项目自动化构建工具，它使用一种基于Groovy的特定领域语言来声明项目设置，而不是传统的XML

Gradle的好处有很多，比如说它的构建脚本是基于Groovy的，这意味着你可以使用Groovy的所有特性，比如说闭包、动态类型、运算符重载等等

Gradle还可以自动下载依赖，这意味着你不用再像Maven那样手动下载依赖

Gradle的构建速度也比Maven快很多，因为它使用了增量编译，只编译那些被修改过的文件

Gradle还支持多项目构建，这意味着你可以在一个构建脚本中构建多个项目

安装Gradle

由于项目使用了Gradle Wrapper，我们不需要安装Gradle，只需要执行Gradle Wrapper即可

```bash
./gradlew
```

Gradle Wrapper会自动下载Gradle并配置环境变量

*至此 开发环境搭建结束*

## III. 如何运行项目