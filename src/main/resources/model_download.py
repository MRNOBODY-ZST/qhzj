import subprocess
import os
from transformers import AutoModel, AutoTokenizer, AutoConfig
import torch
import json
import os

cwd = os.getcwd()
# 设置代理
os.environ['HTTP_PROXY'] = 'http://127.0.0.1:7890'
os.environ['HTTPS_PROXY'] = 'http://127.0.0.1:7890'

# 模型和输出路径
model_relative_path  = r"src\main\resources\models\sentence-transformers\all-mpnet-base-v2"
output_relative_path  = r"src\main\resources\onnx_model"

model_dir = os.path.join(cwd, model_relative_path)
output_dir = os.path.join(cwd, output_relative_path)

print(f"模型路径: {model_dir}")
print(f"输出路径: {output_dir}")
os.makedirs(output_dir, exist_ok=True)

# 安装 Git LFS（如果尚未安装）
try:
    subprocess.run(["git", "lfs", "install"], check=True)
    print("Git LFS 已安装。")
except subprocess.CalledProcessError:
    print("Git LFS 安装失败，请确保 Git 已安装。")

# 使用 Git LFS 下载模型权重文件
try:
    if not os.path.exists(os.path.join(model_dir, "pytorch_model.bin")):
        # 进入模型文件夹并执行 git lfs pull
        subprocess.run(["git", "lfs", "pull"], cwd=model_dir, check=True)
        print("Git LFS 已成功下载模型文件。")
    else:
        print("模型文件已存在，跳过下载步骤。")
except subprocess.CalledProcessError:
    print("Git LFS 下载模型文件失败，请手动检查 Git LFS 配置和模型文件夹。")
    exit(1)

# 确保 config.json 文件包含正确的 model_type
config_path = os.path.join(model_dir, "config.json")
try:
    if os.path.exists(config_path):
        with open(config_path, "r") as config_file:
            config_data = json.load(config_file)
            if "model_type" not in config_data or not config_data["model_type"]:
                config_data["model_type"] = "mpnet"
                with open(config_path, "w") as config_file:
                    json.dump(config_data, config_file, indent=4)
                print(f"已更新 {config_path}，添加 model_type: 'mpnet'")
            else:
                print(f"{config_path} 文件已包含正确的 model_type")
    else:
        raise FileNotFoundError(f"找不到 {config_path}")
except Exception as e:
    print(f"检查或更新 config.json 时发生错误: {e}")
    exit(1)

# 加载预训练的模型和分词器
try:
    print("开始加载预训练模型和分词器...")
    model = AutoModel.from_pretrained(model_dir)
    tokenizer = AutoTokenizer.from_pretrained(model_dir)
    print("本地模型和分词器加载成功。")
except Exception as e:
    print(f"加载本地模型失败: {e}")
    print("尝试从 Hugging Face Hub 下载模型...")
    try:
        model_name = "sentence-transformers/all-mpnet-base-v2"
        model = AutoModel.from_pretrained(model_name)
        tokenizer = AutoTokenizer.from_pretrained(model_name)
        print("从 Hugging Face Hub 下载模型成功。")
    except Exception as e:
        print(f"从 Hugging Face Hub 下载模型时发生错误: {e}")
        exit(1)

# 构建示例输入
text = "This is a sample input for testing ONNX export."
inputs = tokenizer(text, return_tensors="pt")

# 设置 ONNX 输出路径
onnx_path = os.path.join(output_dir, "model.onnx")

# 将模型导出为 ONNX 格式
try:
    torch.onnx.export(
        model,  # 要导出的模型
        (inputs["input_ids"], inputs["attention_mask"]),  # 模型的输入
        onnx_path,  # 保存路径
        input_names=["input_ids", "attention_mask"],  # 输入名称
        output_names=["last_hidden_state"],  # 输出名称
        dynamic_axes={
            "input_ids": {0: "batch_size", 1: "sequence_length"},
            "attention_mask": {0: "batch_size", 1: "sequence_length"},
            "last_hidden_state": {0: "batch_size", 1: "sequence_length"},
        },
        opset_version=13  # ONNX opset 版本
    )
    print(f"ONNX 模型已成功保存至: {onnx_path}")
except Exception as e:
    print(f"导出 ONNX 模型时发生错误: {e}")
    exit(1)
