import socket

results = {
    "21CS001": "Name: Arun    | Marks: 87 | Grade: A | Result: PASS",
    "21CS002": "Name: Bhavya  | Marks: 72 | Grade: B | Result: PASS",
    "21CS003": "Name: Karthik | Marks: 34 | Grade: F | Result: FAIL",
}

HOST = input("Server IP (Enter for 127.0.0.1): ").strip() or "127.0.0.1"
PORT = int(input("Port (Enter for 5000): ").strip() or 5000)

server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server.bind((HOST, PORT))
server.listen(5)
print("Server listening on" , HOST ,":" ,PORT)

while True:
    conn, addr = server.accept()
    print("Connected:", addr)
    while True:
        data = conn.recv(1024).decode().strip().upper()
        if not data or data == "EXIT":
            break
        print("Request for:", data)
        reply = results.get(data, "Register number not found")
        conn.send(reply.encode())
    conn.close()
    print("Client disconnected")