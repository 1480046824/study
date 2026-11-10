import streamlit
import ai_chat_backend as AIChat

# 2. 绘制聊天页面
# 2.1 设置标题
streamlit.title('黑马智聊机器人')

# 2.2 设置分割线
streamlit.divider()

# 2.3 在聊天窗口中设置欢迎语句
# streamlit.chat_message('ai').write("您好，我是小黑，有什么可以帮助您？")
# 处理保存聊天记录:  st.session_state 字典 ，messages列表属性：存储多条会话信息
if 'messages' not in streamlit.session_state:
    streamlit.session_state['messages'] = [{'role': 'ai', 'content': "您好，我是小黑，有什么可以帮助您？"}]

# 2.4将记录的所有聊天内容，展示到聊天窗口
for message in streamlit.session_state['messages']:
    streamlit.chat_message(message['role']).write(message['content'])

# 2.4 设置用户聊天输入框
prompt = streamlit.chat_input("请输入您要问的问题：")

if prompt:
    # 2.5 将用户输入的内容展示到聊天窗口中
    streamlit.chat_message('user').write(prompt)
    streamlit.session_state['messages'].append({'role':'user','content':prompt})
    # 2.6 将用户输入的内容发送本地模型，接收结果()
    with streamlit.spinner("正在思考中,请稍后......"): # 显示进度条增加用户感受
        content = AIChat.get_chat_response(prompt)
    # 2.7 将本地模型返回的结果展示到聊天窗口中
    streamlit.chat_message('ai').write(content)
    streamlit.session_state['messages'].append({'role':'ai','content':content})
