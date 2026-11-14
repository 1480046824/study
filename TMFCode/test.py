import threading

from tqdm import tqdm

from config import Config

print(" ".join("词汇阅读是关键 08年考研暑期英语复习全指南"))
print(Config().device)
for i in tqdm(range(100),"------",ncols=120):
    threading.Event().wait(2)