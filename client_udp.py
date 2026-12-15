import socket

host = input("Server IP (Enter for 127.0.0.1): ").strip() or "127.0.0.1"
port = int(input("Port (Enter for 6000): ").strip() or 6000)
sensor_id = input("Sensor ID: ").strip()

client = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)

while True:
    value = input("Enter temperature in °C (or 'quit'): ").strip()
    if value.lower() == "quit":
        break
    try:
        temp = float(value)
    except ValueError:
        print("Please enter a valid number.")
        continue
    msg = f"Sensor {sensor_id}: {temp} °C"
    client.sendto(msg.encode(), (host, port))
    print("Sent:", msg)

client.close()