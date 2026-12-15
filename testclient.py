import socket

s=socket.socket(socket.AF_INET,socket.SOCK_STREAM,0)
s.connect((socket.gethostname(),5000))
try:
    a=input("enter a string:")
    s.send(a.encode())
    b=s.recv(1024).decode()
    print(b)

except:
    print("error")
