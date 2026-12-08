#include <iostream>

#include <iomanip>

#include <string>

#include <map>

#include <pcap.h>

#include <winsock2.h>

#include <ws2tcpip.h>

#include <cstdint>

using namespace std;

#pragma pack(push, 1)

struct EthernetHeader {

    uint8_t destination[6];

    uint8_t source[6];

    uint16_t type;

};

struct IPv4Header {

    uint8_t versionLength;

    uint8_t tos;

    uint16_t totalLength;

    uint16_t identification;

    uint16_t flagsOffset;

    uint8_t ttl;

    uint8_t protocol;

    uint16_t checksum;

    uint32_t source;

    uint32_t destination;

};

struct TCPHeader {

    uint16_t sourcePort;

    uint16_t destinationPort;

    uint32_t sequence;

    uint32_t acknowledgment;

    uint8_t dataOffset;

    uint8_t flags;

};

struct UDPHeader {

    uint16_t sourcePort;

    uint16_t destinationPort;

    uint16_t length;

    uint16_t checksum;

};

#pragma pack(pop)

uint16_t read16(const uint8_t* p) {

    return (uint16_t(p[0]) << 8) | p[1];

}

uint32_t read32(const uint8_t* p) {

    return (uint32_t(p[0]) << 24) |

           (uint32_t(p[1]) << 16) |

           (uint32_t(p[2]) << 8) | p[3];

}

string macAddress(const uint8_t* p) {

    char out[18];

    snprintf(out, sizeof(out),

        "%02x:%02x:%02x:%02x:%02x:%02x",

        p[0], p[1], p[2], p[3], p[4], p[5]);

    return out;

}

string ipAddress(uint32_t ip) {

    in_addr address{};

    address.s_addr = htonl(ip);

    char out[INET_ADDRSTRLEN];

    inet_ntop(AF_INET, &address, out, sizeof(out));

    return out;

}

int main() {

    string filename;

    cout << "Enter the capture file path: ";

    getline(cin, filename);

    if (filename.size() >= 2 &&

        filename.front() == '"' && filename.back() == '"') {

        filename = filename.substr(1, filename.size() - 2);

    }

    char errorBuffer[PCAP_ERRBUF_SIZE]{};

    pcap_t* handle = pcap_open_offline(

        filename.c_str(), errorBuffer);

    if (!handle) {

        cerr << "Error opening capture file: "

             << errorBuffer << '\n';

        return 1;

    }

    map<string, int> counts;

    int totalPackets = 0;

    struct pcap_pkthdr* header;

    const u_char* packet;

    int result;

    cout << "\nPACKET ANALYSIS REPORT\n";

    cout << string(60, '=') << '\n';

    while ((result = pcap_next_ex(

                handle, &header, &packet)) >= 0) {

        if (result == 0) continue;

        totalPackets++;

        cout << "\nPacket Number: " << totalPackets << '\n';

        cout << string(40, '-') << '\n';

        int linkType = pcap_datalink(handle);

        int offset = 0;

        if (linkType == DLT_EN10MB) {

            if (header->caplen < 14) continue;

            cout << "ETHERNET HEADER\n";

            cout << "Source MAC      : "

                 << macAddress(packet + 6) << '\n';

            cout << "Destination MAC : "

                 << macAddress(packet) << '\n';

            uint16_t type = read16(packet + 12);

            cout << "Frame Type      : 0x"

                 << hex << type << dec << '\n';

            counts["Ethernet"]++;

            offset = 14;

            while ((type == 0x8100 || type == 0x88A8) &&

                   header->caplen >=

                       static_cast<bpf_u_int32>(offset + 4)) {

                type = read16(packet + offset + 2);

                offset += 4;

            }

            if (type != 0x0800) continue;

        } else if (linkType == DLT_RAW) {

            offset = 0;

        } else if (linkType == DLT_NULL ||

                   linkType == DLT_LOOP) {

            offset = 4;

        } else {

            continue;

        }

        if (header->caplen <

            static_cast<bpf_u_int32>(offset + 20))

            continue;

        const uint8_t* ip = packet + offset;

        int version = ip[0] >> 4;

        if (version != 4) continue;

        int ipHeaderLength = (ip[0] & 0x0F) * 4;

        if (ipHeaderLength < 20 ||

            header->caplen <

                static_cast<bpf_u_int32>(offset + ipHeaderLength))

            continue;

        uint16_t ipTotalLength = read16(ip + 2);

        uint8_t protocol = ip[9];

        uint32_t sourceIP = read32(ip + 12);

        uint32_t destinationIP = read32(ip + 16);

        cout << "\nIP HEADER\n";

        cout << "Version         : " << version << '\n';

        cout << "Header Length   : "

             << ipHeaderLength << " bytes\n";

        cout << "Total Length    : " << ipTotalLength << '\n';

        cout << "TTL             : " << int(ip[8]) << '\n';

        cout << "Protocol Number : " << int(protocol) << '\n';

        cout << "Source IP       : " << ipAddress(sourceIP) << '\n';

        cout << "Destination IP  : "

             << ipAddress(destinationIP) << '\n';

        counts["IP"]++;

        size_t transportOffset = offset + ipHeaderLength;

        size_t capturedLength = header->caplen;

        size_t ipEnd = min(

            capturedLength,

            static_cast<size_t>(offset) + ipTotalLength);

        if (transportOffset > ipEnd) continue;

        if (protocol == 6 && ipEnd - transportOffset >= 20) {

            const uint8_t* tcp = packet + transportOffset;

            uint16_t sourcePort = read16(tcp);

            uint16_t destinationPort = read16(tcp + 2);

            uint32_t sequence = read32(tcp + 4);

            uint32_t acknowledgment = read32(tcp + 8);

            uint8_t flags = tcp[13];

            cout << "\nTCP HEADER\n";

            cout << "Source Port      : " << sourcePort << '\n';

            cout << "Destination Port : "

                 << destinationPort << '\n';

            cout << "Sequence Number  : " << sequence << '\n';

            cout << "Acknowledgment   : "

                 << acknowledgment << '\n';

            cout << "Flags            : ";

            if (flags & 0x02) cout << "SYN ";

            if (flags & 0x10) cout << "ACK ";

            if (flags & 0x01) cout << "FIN ";

            if (flags & 0x04) cout << "RST ";

            if (flags & 0x08) cout << "PSH ";

            if (flags & 0x20) cout << "URG ";

            cout << '\n';

            counts["TCP"]++;

        } else if (protocol == 17 &&

                   ipEnd - transportOffset >= 8) {

            const uint8_t* udp = packet + transportOffset;

            cout << "\nUDP HEADER\n";

            cout << "Source Port      : " << read16(udp) << '\n';

            cout << "Destination Port : "

                 << read16(udp + 2) << '\n';

            cout << "Length            : " << read16(udp + 4) << '\n';

            cout << "Checksum          : " << read16(udp + 6) << '\n';

            counts["UDP"]++;

        }

    }

    cout << "\n" << string(60, '=') << '\n';

    cout << "SUMMARY\n";

    cout << "Total packets analyzed: " << totalPackets << '\n';

    for (const string& protocol :

         {"Ethernet", "IP", "TCP", "UDP"}) {

        cout << protocol << " packets: "

             << counts[protocol] << '\n';

    }

    pcap_close(handle);

    return 0;

}

