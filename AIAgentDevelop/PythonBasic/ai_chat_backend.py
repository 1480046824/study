import ollama

def get_chat_response(prompt: str):
    content = ""
    try:
        # 2. 通过ollama库 访问 本地ollama服务
        # 2.1 构建ollama客户端：和指定的模型对接
        chatClient = ollama.Client(host="http://localhost:11434")
        # 2.2 通过ollama客户端 和本地ollama模型交互：发起会话请求，接收结果
        content = chatClient.chat(model='deepseek-r1:1.5b', messages=[{'role': 'user', 'content': prompt}])
        # 2.3 返回响应的消息内容
    except:
        content = "服务器繁忙，请稍后尝试......"
    finally:
        print(content)
        return content
if __name__ == '__main__':
    get_chat_response(input("请输入"))