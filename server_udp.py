import socket

HOST = input("Server IP (Enter for 127.0.0.1): ").strip() or "127.0.0.1"
PORT = int(input("Port (Enter for 6000): ").strip() or 6000)

server = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
server.bind((HOST, PORT))
print("Monitoring server started on", HOST,":", PORT, "(Ctrl+C to stop)")

try:
    while True:
        data, addr = server.recvfrom(1024)
        print(f"Reading from {addr}: {data.decode()}")
except KeyboardInterrupt:
    print("\nServer stopped")
finally:
    server.close()