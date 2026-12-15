import socket

host = input("Server IP (Enter for 127.0.0.1): ").strip() or "127.0.0.1"
port = int(input("Port (Enter for 5000): ").strip() or 5000)

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect((host, port))

while True:
    reg_no = input("Enter register number (or 'exit'): ").strip()
    if reg_no.lower() == "exit":
        client.send(b"EXIT")
        break

    if not reg_no:
        continue
    client.send(reg_no.encode())
    print("Result ->", client.recv(1024).decode())

client.close()