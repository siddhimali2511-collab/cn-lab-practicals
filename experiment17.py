
from scapy.all import rdpcap, Ether, IP, TCP, UDP
from collections import Counter

filename = input("Enter the capture file path: ").strip().strip('"')

try:
    packets = rdpcap(filename)
    counts = Counter()

    print("\nPACKET ANALYSIS REPORT")
    print("=" * 60)

    for number, packet in enumerate(packets, start=1):
        print(f"\nPacket Number: {number}")
        print("-" * 40)

        if Ether in packet:
            eth = packet[Ether]
            counts["Ethernet"] += 1
            print("ETHERNET HEADER")
            print("Source MAC      :", eth.src)
            print("Destination MAC :", eth.dst)
            print("Frame Type      :", hex(eth.type))

        if IP in packet:
            ip = packet[IP]
            counts["IP"] += 1
            print("\nIP HEADER")
            print("Version         :", ip.version)
            print("Header Length   :", ip.ihl * 4, "bytes")
            print("Total Length    :", ip.len)
            print("TTL             :", ip.ttl)
            print("Protocol Number :", ip.proto)
            print("Source IP       :", ip.src)
            print("Destination IP  :", ip.dst)

        if TCP in packet:
            tcp = packet[TCP]
            counts["TCP"] += 1
            print("\nTCP HEADER")
            print("Source Port      :", tcp.sport)
            print("Destination Port :", tcp.dport)
            print("Sequence Number  :", tcp.seq)
            print("Acknowledgment   :", tcp.ack)
            print("Flags            :", tcp.flags)

        elif UDP in packet:
            udp = packet[UDP]
            counts["UDP"] += 1
            print("\nUDP HEADER")
            print("Source Port      :", udp.sport)
            print("Destination Port :", udp.dport)
            print("Length            :", udp.len)
            print("Checksum          :", udp.chksum)

    print("\n" + "=" * 60)
    print("SUMMARY")
    print("Total packets analyzed:", len(packets))
    for protocol in ["Ethernet", "IP", "TCP", "UDP"]:
        print(f"{protocol} packets: {counts[protocol]}")

except FileNotFoundError:
    print("Error: Capture file not found. Check the file path.")
except Exception as error:
    print("Error while analyzing capture:", error)
