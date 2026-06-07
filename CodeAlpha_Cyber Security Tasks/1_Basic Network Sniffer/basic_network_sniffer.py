import socket

def main():
    try:
        sniffer = socket.socket(socket.AF_INET, socket.SOCK_RAW, socket.IPPROTO_IP)
        sniffer.bind((socket.gethostbyname(socket.gethostname()), 0))

        sniffer.setsockopt(socket.IPPROTO_IP, socket.IP_HDRINCL, 1)
        sniffer.ioctl(socket.SIO_RCVALL, socket.RCVALL_ON)

        print("Network Sniffer Started...\n")

        for _ in range(5):
            raw_data, addr = sniffer.recvfrom(65565)
            print("Packet Captured")
            print(f"Source Address : {addr}")
            print(f"Raw Data (first 40 bytes): {raw_data[:40]}\n")

        sniffer.ioctl(socket.SIO_RCVALL, socket.RCVALL_OFF)

    except PermissionError:
        print("ERROR: Run VS Code as Administrator")

if __name__ == "__main__":
    main()
