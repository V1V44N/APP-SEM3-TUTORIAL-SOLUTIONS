import socket

s=socket.socket(socket.AF_INET, socket.SOCK_STREAM, 0)
s.bind((socket.gethostname(), 5000))
s.listen(1)
print("client address: ",socket.gethostbyname(socket.gethostname()),":",5000)
conn,addr=s.accept()
try:
    a=conn.recv(1000).decode()
    print("received:",a)
    conn.send(a.upper().encode())
    print("sent",a.upper())
except:
    print("error")

