import onnxruntime as ort
import numpy as np

# 创建推理会话
onnx_model_path = "F:/Code/qhzj/qhzj/src/main/resources/onnx_model/model.onnx"
session = ort.InferenceSession(onnx_model_path)

# 获取模型输入输出的信息
inputs = session.get_inputs()
input_names = [input_.name for input_ in inputs]

# 打印输入信息
for input_ in inputs:
    print(f"Input name: {input_.name}, shape: {input_.shape}, type: {input_.type}")

# 设置动态维度为具体值，例如 batch_size 为 1 和序列长度为 10
batch_size = 1
seq_length = 10

# 创建输入数据
input_feed = {}
for input_ in inputs:
    input_name = input_.name
    input_shape = [batch_size, seq_length]
    # 注意：确保数据类型为 int64
    input_feed[input_name] = np.random.randint(0, 2, size=input_shape).astype(np.int64)

# 运行推理
outputs = session.run(None, input_feed)

# 打印输出
print("模型推理输出：", outputs)
