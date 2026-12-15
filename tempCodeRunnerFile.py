import socket

s=socket.socket(socket.AF_INET,socket.SOCK_STREAM,0)

s.bind((socket.gethostname(),5000))
s.listen(5)
conn,addr= s.accept()
try:
    conn.send(b"hi")
    a=conn.recv(1000).decode()
    if a=="hello":
        print("success")
    elif a=="bye":
        print("bye")
except:
    print("error")
