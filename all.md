Computer Networks Experiments 
Name: Siddhi Sunil Mali
Roll No.: 59
Division:CS-G-B3
PRN.: 12413596

Experiment No. 1

1. Title
Write a program in C++/JAVA to implement –
a.	 Unipolar NRZ,
b.	Polar 
c.	NRZ
d.	NRZ Inverted
e.	Bipolar Encoding
f.	Manchester Encoding 
g.	Differential Manchester Encoding. 

2. Theory

Introduction to Line Coding
Line coding is a process in digital communication in which binary data, consisting of 0s and 1s, is converted into digital signal patterns for transmission through a communication channel. Since computers generate data in binary form, a suitable encoding method is required to represent these bits as electrical or digital signal levels.
Different line coding methods use voltage levels and signal transitions to distinguish between binary 0 and binary 1. The choice of encoding technique affects synchronization, bandwidth requirements, and the reliability of data transmission. Several line coding schemes are used in computer networks and digital communication systems.
Types of Line Coding Techniques
1. Unipolar NRZ (Non-Return-to-Zero)
Unipolar NRZ uses a single voltage polarity to represent binary information. A positive voltage indicates binary 1, whereas binary 0 is represented by zero voltage. The signal maintains its assigned level throughout the bit period instead of returning to zero after each bit.
This method is easy to design and implement. However, it can produce a DC component, and long sequences of identical bits may make synchronization difficult for the receiver.
2. Polar NRZ
Polar NRZ represents binary data using two voltage levels of opposite polarity. A positive voltage is assigned to binary 1, while a negative voltage represents binary 0. The selected voltage remains constant for the duration of each bit.
Compared with unipolar NRZ, this technique makes better use of the available voltage levels. However, consecutive identical bits may not produce signal transitions, which can create clock synchronization problems.
3. NRZ-I (Non-Return-to-Zero Inverted)
NRZ-I is a differential encoding method in which the transmitted bit is identified by whether the signal level changes. In the convention used here, binary 1 causes a transition at the beginning of the bit interval, whereas binary 0 does not cause a transition.
The resulting signal depends on its previous state rather than only on a fixed voltage assigned to each bit. This approach can reduce dependence on the absolute polarity of the received signal, although long sequences of zeros may still cause synchronization difficulties.
4. Bipolar Encoding
Bipolar encoding uses three possible signal levels: positive voltage, zero voltage, and negative voltage. Alternate Mark Inversion (AMI) is a commonly used bipolar encoding technique.
In AMI, binary 0 is represented by zero voltage, while successive binary 1s are transmitted alternately using positive and negative pulses. The polarity of the pulses therefore changes with each successive 1.
This method helps reduce the DC component in the transmitted signal. In addition, an unexpected violation of the alternating-polarity rule can indicate a transmission error.
5. Manchester Encoding
Manchester encoding represents each bit through a signal transition at the middle of the bit interval. This transition carries information about the bit and also helps the receiver synchronize its clock with the incoming signal.
Using the convention followed here, binary 0 is represented by a low-to-high transition, whereas binary 1 is represented by a high-to-low transition.
Since every bit contains a transition, Manchester encoding provides reliable synchronization. Its main limitation is the higher bandwidth requirement compared with many NRZ encoding methods.
6. Differential Manchester Encoding
Differential Manchester encoding combines a mandatory transition in the middle of every bit interval with an additional rule at the beginning of the interval to represent data.
In the convention used here, binary 0 is indicated by a transition at the beginning of the bit period, while binary 1 is indicated by the absence of a transition at the beginning. The transition in the middle is always present and supports synchronization.
Because information is represented through changes in the signal rather than its absolute voltage polarity, this technique is less sensitive to polarity reversal. However, it requires sufficient bandwidth to accommodate the signal transitions.


3. Code 
#include<iostream>
#include<string>
#include<vector>
using namespace std;

void unipolarNRZ(string bits)
{
    for(char bit : bits)
    {
        if(bit != '0' && bit != '1')
        {
            cout<<"\n Invalid input.Please enter 0 or 1.";
            return;
        }
    }

    cout<<"\n Unipolar NRZ :"<<endl;
    cout<<"\n +V  ";

    for(char bit : bits)
    {
        if(bit=='1')
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(int i=0;i<bits.length();i++)
    {
        if(bits[i] != bits[i+1])
        {
            cout<<"|   ";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<"\n 0V  ";

    for(char bit : bits)
    {
        if(bit=='0')
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(char bit : bits)
    {
        cout<<"  "<<bit<<" ";
    }

    cout<<endl;

}

void polarNRZl(string bits)
{
    for(char bit : bits)
    {
        if(bit != '0' && bit != '1')
        {
            cout<<"\n Invalid input.Please enter 0 or 1.";
            return;
        }
    }

    cout<<"\n Polar NRZ-l :"<<endl;
    cout<<"\n +V  ";

    for(char bit : bits)
    {
        if(bit=='0')
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(int i=0;i<bits.length();i++)
    {
        if(bits[i] != bits[i+1])
        {
            cout<<"|   ";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<"\n 0V  ";

    for(char bit : bits)
    {
        if(bit=='1')
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(char bit : bits)
    {
        cout<<"  "<<bit<<" ";
    }

    cout<<endl;

}

void polarNRZi(string bits)
{
    for(char bit : bits)
    {
        if(bit != '0' && bit != '1')
        {
            cout<<"\n Invalid input.Please enter 0 or 1.";
            return;
        }
    }

    vector<int> levels;
    int currentLevel=1;

    for(char bit : bits)
    {
        if(bit=='1')
        {
            currentLevel=-currentLevel;
        }
        levels.push_back(currentLevel);
    }

    cout<<"\n Polar NRZ-i :"<<endl;
    cout<<"\n +V  ";

    for(int level : levels)
    {
        if(level==1)
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(int i=0;i<levels.size()-1;i++)
    {
        if(levels[i] != levels[i+1])
        {
            cout<<"|   ";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<"\n -V  ";

    for(int level : levels)
    {
        if(level==-1)
        {
            cout<<"----";
        }
        else
        {
            cout<<"    ";
        }
    }

    cout<<endl;
    cout<<"    ";

    for(char bit : bits)
    {
        cout<<"  "<<bit<<" ";
    }

    cout<<endl;

}

void bipolar(string bits)
{
    for (char bit : bits)
    {
        if (bit != '0' && bit != '1')
        {
            cout << "\nInvalid input!";
            return;
        }
    }

    vector<int> levels;

    int current = -1;

    for (char bit : bits)
    {
        if (bit == '1')
        {
            current = -current;
            levels.push_back(current);
        }
        else
        {
            levels.push_back(0);
        }
    }

    cout << "\nBipolar :\n";

    cout << "\n+V  ";

    for (int level : levels)
    {
        if (level == 1)
            cout << "----";
        else
            cout << "    ";
    }

    cout << "\n   ";

    for (int i = 0; i < levels.size() - 1; i++)
    {
        if (levels[i] != levels[i + 1])
            cout << "   | ";
        else
            cout << "     ";
    }

    cout << "\n0V  ";

    for (int level : levels)
    {
        if (level == 0)
            cout << "----";
        else
            cout << "    ";
    }

    cout << "\n   ";

    for (int i = 0; i < levels.size() - 1; i++)
    {
        if (levels[i] != levels[i + 1])
            cout << "   | ";
        else
            cout << "     ";
    }

    cout << "\n-V  ";

    for (int level : levels)
    {
        if (level == -1)
            cout << "----";
        else
            cout << "    ";
    }

    cout << "\n   ";

    for (char bit : bits)
    {
        cout << "  " << bit << "  ";
    }

    cout << endl;
}

void manchester(string bits)
{
    for(char bit : bits)
    {
        if(bit != '0' && bit != '1')
        {
            cout << "\nInvalid input!";
            return;
        }
    }

    cout << "\nManchester Encoding:\n";

    cout << "\n+V  ";

    for(char bit : bits)
    {
        if(bit == '0')
            cout << "--  ";
        else
            cout << "  --";
    }

    cout << "\n    ";

    for(char bit : bits)
    {
        cout << "  | ";
    }

    cout << "\n-V  ";

    for(char bit : bits)
    {
        if(bit == '1s')
            cout << "  --";
        else
            cout << "--  ";
    }

    cout << "\n    ";

    for(char bit : bits)
    {
        cout << " " << bit << "  ";
    }

    cout << endl;
}

void differentialManchester(string bits)
{
    for(char bit : bits)
    {
        if(bit != '0' && bit != '1')
        {
            cout << "\nInvalid input!";
            return;
        }
    }

    vector<pair<int,int>> levels;

    int current = 1;

    for(char bit : bits)
    {
        if(bit == '0')
        {
            current = -current;
        }

        int firstHalf = current;

        current = -current;

        int secondHalf = current;

        levels.push_back({firstHalf, secondHalf});
    }

    cout << "\nDifferential Manchester:\n";

    cout << "\n+V  ";

    for(auto p : levels)
    {
        if(p.first == 1)
            cout << "--";
        else
            cout << "  ";

        if(p.second == 1)
            cout << "--";
        else
            cout << "  ";
    }

    cout << "\n    ";

    for(auto p : levels)
    {
        cout << "  | ";
    }

    cout << "\n-V  ";

    for(auto p : levels)
    {
        if(p.first == -1)
            cout << "--";
        else
            cout << "  ";

        if(p.second == -1)
            cout << "--";
        else
            cout << "  ";
    }

    cout << "\n    ";

    for(char bit : bits)
    {
        cout << " " << bit << "  ";
    }

    cout << endl;
}

int main()
{
    string bits;
    int ch;

    cout<<"\n Line Encoding Menu \n 1.Unipolar NRZ \n 2.Polar NRZ-l \n 3.Polar NRZ-i \n 4.Bipolar  \n 5.Manchester \n 6.Differential Manchester";
    cout<<"\n Enter choice: ";
    cin>>ch;

    cout<<"\n Enter string: ";
    cin>>bits;

    switch(ch)
    {
        case 1:
        unipolarNRZ(bits);
        break;

        case 2:
        polarNRZl(bits);
        break;

        case 3:
        polarNRZi(bits);
        break;

        case 4:
        bipolar(bits);
        break;

        case 5:
        manchester(bits);
        break;

        case 6:
        differentialManchester(bits);
        break;

        default:
        cout<<"\n Invalid Choice!";
    }

    return 0;
}

4. Output
 
 
 

 

 

 

 




















Experiment No. 2

1. Title
Setting up small computer networks and Hands on networking commands:
a)	Set up a small wired and wireless network of 2 to 4 computers using Hub/Switch/Access point. It includes installation of LAN Cards, Preparation of Cables/ Installation and Configuration of Access Point, Assigning unique IP addresses and use of ping utility. Hands on for network commands - ping, pathping, ipconfig/ifconfig, arp, netstat, nbtstat, nslookup, route, traceroute/tracert, nmap.
b)	Switch and Router Configuration using Cisco Packet Tracer and Switch Port Assignment.
1.	Aim

Setting Up Small Computer Networks and Hands-on Networking Commands; Switch and Router Configuration Using Cisco Packet Tracer

2.	Theory

A computer network is a collection of interconnected devices that communicate and share resources. A Local Area Network (LAN) connects computers within a limited geographical area, such as a laboratory, office, or building.
A wired network uses Ethernet cables to connect computers through a hub or switch. A wireless network uses an access point to allow wireless devices to communicate. Each device is assigned a unique IP address and subnet mask to enable communication within the network. The ping utility is used to test connectivity between devices.
Networking commands help monitor and troubleshoot network communication:
•	ping: Checks connectivity between two devices.
•	pathping: Identifies network path information and packet loss.
•	ipconfig/ifconfig: Displays network interface configuration.
•	arp: Displays the mapping between IP addresses and MAC addresses.
•	netstat: Displays active network connections and listening ports.
•	nbtstat: Displays NetBIOS information on Windows.
•	nslookup: Queries DNS servers to resolve domain names.
•	route: Displays and manages the IP routing table.
•	traceroute/tracert: Displays the route taken by packets to reach a destination.
•	nmap: Scans hosts and identifies open ports.
Cisco Packet Tracer is a network simulation tool used to create and configure network topologies. Switches connect devices within a LAN, while routers forward packets between different networks. Router interfaces must be configured with appropriate IP addresses and enabled using the no shutdown command. Switch ports connect end devices and routers, allowing communication across the network.

3.	Code

A. Network Setup and Networking Commands
The following commands were executed in the Windows Command Prompt to examine network connectivity and configuration.
ping 8.8.8.8
pathping google.com
ipconfig
arp -a
netstat
nbtstat -n
nslookup google.com
route print
tracert google.com
nmap 127.0.0.1
In Cisco Packet Tracer, the following configurations were performed.
 
 
PC0 configuration:
•	IP address: 192.168.10.2
•	Subnet mask: 255.255.255.0
•	Default gateway: 192.168.10.1
PC1 configuration:
•	IP address: 192.168.10.3
•	Subnet mask: 255.255.255.0
•	Default gateway: 192.168.10.1
Router configuration:
enable
configure terminal
interface gigabitEthernet 0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
exit
end
Connectivity testing:
ping 192.168.10.1
ping 192.168.10.2
ping 192.168.10.3
The commands were used to verify communication between the PCs and the router. The IP addresses were configured according to the network topology.          


B. Switch and Router Configuration Using Cisco Packet Tracer
1. Switch Configuration
enable
configure terminal
hostname Switch0
interface range fastEthernet 0/1-2
switchport mode access
no shutdown
exit
interface gigabitEthernet 0/1
no shutdown
exit
end
show interfaces status
2. Router Configuration
enable
configure terminal
hostname Router1
interface gigabitEthernet 0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
exit
end
show ip interface brief
3. PC IP Address Assignment
Device	IP Address	Subnet Mask	Default Gateway
PC0	192.168.10.2	255.255.255.0	192.168.10.1
PC1	192.168.10.3	255.255.255.0	192.168.10.1
The PC IP addresses were assigned through Desktop → IP Configuration → Static in Cisco Packet Tracer.
4. Switch Port Assignment
•	FastEthernet0/1: Connected to PC0.
•	FastEthernet0/2: Connected to PC1.
•	GigabitEthernet0/1: Connected to Router1.
5. Connectivity Testing
ping 192.168.10.1
ping 192.168.10.2
ping 192.168.10.3
The switch ports were assigned to the respective devices, and the router interface was configured and enabled. Connectivity was verified using the ping command, with successful replies confirming communication between the PCs and the router.


       






























Experiment No. 3

1. Title
Write a program for error detection and correction for 7/8 bits ASCII codes using Hamming Codes or CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

2. Theory
Hamming Code
Hamming Code is an error-control method used in digital communication to identify and correct errors in transmitted data. It works by adding extra bits, known as parity bits, to the original data before transmission.
The parity bits are inserted at positions numbered as powers of two, such as 1, 2, 4, and so on. The other positions are occupied by data bits. For example, in Hamming (7,4), four data bits and three parity bits are combined to create a 7-bit codeword.
When the receiver gets the codeword, it checks the parity bits to calculate a value called the syndrome. This value indicates the position of a single-bit error, if one is present, so the incorrect bit can be corrected. Standard Hamming (7,4) can correct single-bit errors, but it cannot reliably detect all multiple-bit errors.
Wireshark
Wireshark is a network analysis tool that captures and displays packets travelling between devices over a network. It helps users examine packet details, identify the protocols involved, and understand how data is exchanged.
In a peer-to-peer communication experiment, encoded data can be transmitted from one device to another. Wireshark can then be used to capture the network traffic and inspect the packets exchanged between the two endpoints. This makes it easier to observe and analyze the communication process.
3. Code 

#include <iostream>
#include <string>
using namespace std;

int main()
{
    string data;

    cout << "Enter 4 data bits: ";
    cin >> data;

    if (data.length() != 4)
    {
        cout << "Enter exactly 4 bits!";
        return 0;
    }

    for (char c : data)
    {
        if (c != '0' && c != '1')
        {
            cout << "Invalid input!";
            return 0;
        }
    }

    int h[8] = {0};

    h[3] = data[0] - '0';
    h[5] = data[1] - '0';
    h[6] = data[2] - '0';
    h[7] = data[3] - '0';

    h[1] = h[3] ^ h[5] ^ h[7];
    h[2] = h[3] ^ h[6] ^ h[7];
    h[4] = h[5] ^ h[6] ^ h[7];

    cout << "\nHamming Code: ";
    for (int i = 1; i <= 7; i++)
        cout << h[i];

    cout << "\n\nEnter bit position to corrupt (1-7, 0 for none): ";
    int errorPosition;
    cin >> errorPosition;

    if (errorPosition < 0 || errorPosition > 7)
    {
        cout << "Invalid position!";
        return 0;
    }

    int received[8];
    for (int i = 1; i <= 7; i++)
        received[i] = h[i];

    if (errorPosition != 0)
        received[errorPosition] ^= 1;

    cout << "\nReceived Codeword: ";
    for (int i = 1; i <= 7; i++)
        cout << received[i];

    int s1 = received[1] ^ received[3] ^
             received[5] ^ received[7];

    int s2 = received[2] ^ received[3] ^
             received[6] ^ received[7];

    int s4 = received[4] ^ received[5] ^
             received[6] ^ received[7];

    int syndrome = s1 + (s2 * 2) + (s4 * 4);

    cout << "\nSyndrome: " << syndrome;

    if (syndrome != 0)
    {
        cout << "\nError detected at bit position: "
             << syndrome;

        received[syndrome] ^= 1;
        cout << "\nError corrected.";
    }
    else
    {
        cout << "\nNo error detected.";
    }

    cout << "\nCorrected Codeword: ";
    for (int i = 1; i <= 7; i++)
        cout << received[i];

    cout << endl;
    return 0;
}

4. Output

 


Experiment No. 4

1. Title
Write a program for error detection and correction using  CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

2. Theory
Error Detection Using CRC
Cyclic Redundancy Check (CRC) is a method used in computer networks to check whether data has been altered or corrupted during transmission. It is widely implemented in communication protocols to verify the accuracy of received data.
In this technique, the sender performs binary division on the data using a fixed binary pattern called the generator polynomial or divisor. The division follows modulo-2 arithmetic, where XOR (Exclusive OR) operations are used instead of normal subtraction.
The remainder obtained after division is known as the CRC remainder. This remainder is attached to the original data to generate a codeword, which is then transmitted to the receiver.
At the receiving end, the same divisor is used to divide the received codeword. If the remainder is zero, no error is indicated by the CRC check. If the remainder is non-zero, it indicates that an error has been detected. However, some error patterns may remain undetected even when the remainder is zero.
CRC is widely used because it can identify many types of transmission errors, particularly burst errors. Its main purpose is error detection; it does not directly correct corrupted data.
Working of CRC
1.	The sender takes the binary message and selects a generator polynomial.
2.	Additional zeros are added to the end of the message according to the degree of the generator polynomial.
3.	The modified message is divided by the generator using modulo-2 division and XOR operations.
4.	The resulting remainder is attached to the original message to create the final codeword.
5.	The codeword is transmitted to the receiver, which divides it by the same generator polynomial.
6.	The receiver examines the remainder. A non-zero remainder indicates a detected error, while a zero remainder means that no error was detected by the CRC check.

3. Code 
#include <iostream>
#include <string>
using namespace std;

string xorOperation(string a, string b)
{
    string result = "";

    for (int i = 1; i < b.length(); i++)
    {
        result += (a[i] == b[i]) ? '0' : '1';
    }

    return result;
}

string division(string dividend, string divisor)
{
    int divisorLength = divisor.length();
    string temp = dividend.substr(0, divisorLength);
    int i = divisorLength;

    while (i < dividend.length())
    {
        if (temp[0] == '1')
            temp = xorOperation(temp, divisor);
        else
            temp = xorOperation(temp, string(divisorLength, '0'));

        temp += dividend[i];
        i++;
    }

    if (temp[0] == '1')
        temp = xorOperation(temp, divisor);
    else
        temp = xorOperation(temp, string(divisorLength, '0'));

    return temp;
}

bool isBinary(string s)
{
    for (char bit : s)
    {
        if (bit != '0' && bit != '1')
            return false;
    }

    return !s.empty();
}

int main()
{
    string data, divisor;

    cout << "Enter data bits: ";
    cin >> data;

    cout << "Enter divisor: ";
    cin >> divisor;

    if (!isBinary(data) || !isBinary(divisor))
    {
        cout << "Invalid input! Enter only binary bits.";
        return 0;
    }

    if (divisor.length() < 2 || divisor[0] != '1')
    {
        cout << "Invalid divisor!";
        return 0;
    }

    int zeros = divisor.length() - 1;

    string appendedData = data + string(zeros, '0');
    string crc = division(appendedData, divisor);
    cout << "\nCRC Remainder: " << crc << endl;
    string codeWord = data + crc;

    cout << "Transmitted Codeword: " << codeWord << endl;

    string received;

    cout << "\nEnter received codeword "
         << "(press 0 to use transmitted codeword): ";
    cin >> received;

    if (received == "0")
        received = codeWord;

    if (!isBinary(received) ||
        received.length() != codeWord.length())
    {
        cout << "Invalid received codeword!";
        return 0;
    }

    string remainder = division(received, divisor);
    cout << "\nReceiver Remainder: " << remainder << endl;
    bool error = false;

    for (char bit : remainder)
    {
        if (bit == '1')
        {
            error = true;
            break;
        }
    }

    if (error)
        cout << "Error detected in received data." << endl;
    else
        cout << "No error detected." << endl;

    return 0;
}

4. Output
   



Experiment No. 5

1. Title
Write a program to simulate One Bit ARQ of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode. 

2. Theory
Automatic Repeat reQuest (ARQ) – One-Bit Stop-and-Wait ARQ
Automatic Repeat reQuest (ARQ) is a technique used in data communication to achieve reliable data transfer. It uses acknowledgements (ACKs), timers, and retransmission of frames to handle transmission failures, such as lost frames or damaged data.
One-Bit Stop-and-Wait ARQ is a basic error-control protocol in which the sender sends a single frame and waits for an acknowledgement before proceeding with the next one. Each frame carries a 1-bit sequence number, either 0 or 1. These alternating numbers help the receiver distinguish new frames from retransmitted duplicates.
Working of the Protocol
1.	The sender transmits a frame containing sequence number 0 or 1.
2.	The receiver checks the incoming frame for errors. If the frame is received correctly, it sends an acknowledgement (ACK).
3.	Once the sender receives the expected acknowledgement, it sends the next frame using the alternate sequence number.
4.	If a frame or its acknowledgement is lost, the sender's timer expires, and the sender retransmits the previous frame.
5.	The receiver checks the sequence number to recognize duplicate frames. If a frame is received again, it acknowledges it without delivering the same data to the upper layer twice.
Advantages
•	Easy to understand and implement.
•	Helps maintain reliable communication through acknowledgements and retransmissions.
•	Uses sequence numbers to recognize duplicate frames.
•	Ensures that frames are processed in the correct order.

3. Code 
ARQServer.java

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ARQServer {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("1-Bit ARQ Server - Stop-and-Wait");

        System.out.print("Simulate loss of the first ACK? (y/n): ");
        boolean simulateAckLoss =
                keyboard.nextLine().trim().equalsIgnoreCase("y");

        boolean ackDropped = false;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server waiting on port " + PORT + "...");

            try (Socket socket = serverSocket.accept();
                 DataInputStream input =
                         new DataInputStream(socket.getInputStream());
                 DataOutputStream output =
                         new DataOutputStream(socket.getOutputStream())) {

                System.out.println("Client connected: "
                        + socket.getInetAddress());

                int numberOfFrames = input.readInt();
                int nextFrame = 1;
                int expectedBit = 0;

                while (nextFrame <= numberOfFrames) {
                    String message = input.readUTF();
                    String[] parts = message.split("\\|", 3);

                    int frameNumber = Integer.parseInt(parts[0]);
                    int bit = Integer.parseInt(parts[1]);
                    String data = parts[2];

                    System.out.println("\nRECEIVED: Frame " + frameNumber
                            + " | Bit " + bit
                            + " | Data: " + data);

                    if (frameNumber == nextFrame
                            && bit == expectedBit) {

                        System.out.println("Frame accepted and delivered.");

                        // Mark this frame as received.
                        nextFrame++;
                        expectedBit = 1 - expectedBit;

                        if (simulateAckLoss && !ackDropped) {
                            System.out.println(
                                    "SIMULATION: First ACK lost!");
                            ackDropped = true;
                            continue;
                        }

                        output.writeUTF(
                                "ACK|" + bit + "|" + frameNumber);
                        output.flush();

                        System.out.println("ACK " + bit
                                + " sent for Frame " + frameNumber);

                    } else if (frameNumber < nextFrame) {
                        // Duplicate frame: do not deliver the data again.
                        System.out.println(
                                "Duplicate frame detected. Data not delivered again.");

                        output.writeUTF(
                                "ACK|" + bit + "|" + frameNumber);
                        output.flush();

                        System.out.println("ACK " + bit
                                + " resent for Frame " + frameNumber);

                    } else {
                        System.out.println(
                                "Unexpected frame or sequence bit.");

                        output.writeUTF(
                                "NACK|" + expectedBit + "|" + nextFrame);
                        output.flush();
                    }
                }

                System.out.println("\nAll frames received successfully.");
            }

        } catch (IOException | NumberFormatException error) {
            System.out.println("Server error: " + error.getMessage());
        }
    }
}

ARQClient.java

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

public class ARQClient {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int ACK_TIMEOUT_MS = 5000;

    public static void main(String[] args) {
        try (BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))) {

            System.out.println("1-Bit ARQ Client - Stop-and-Wait");

            int numberOfFrames;

            while (true) {
                System.out.print("Enter number of frames: ");

                try {
                    numberOfFrames = Integer.parseInt(keyboard.readLine());

                    if (numberOfFrames > 0) {
                        break;
                    }
                } catch (NumberFormatException ignored) {
                    // Ask again for invalid input.
                }

                System.out.println("Enter a positive number.");
            }

            List<String> frames = new ArrayList<>();

            for (int i = 0; i < numberOfFrames; i++) {
                System.out.print("Enter data for Frame "
                        + (i + 1) + ": ");
                frames.add(keyboard.readLine());
            }

            try (Socket socket = new Socket(HOST, PORT);
                 DataInputStream input =
                         new DataInputStream(socket.getInputStream());
                 DataOutputStream output =
                         new DataOutputStream(socket.getOutputStream())) {

                socket.setSoTimeout(ACK_TIMEOUT_MS);

                output.writeInt(numberOfFrames);
                output.flush();

                for (int i = 0; i < numberOfFrames; i++) {
                    int frameNumber = i + 1;
                    int bit = i % 2;
                    int attempt = 0;
                    boolean acknowledged = false;

                    while (!acknowledged) {
                        attempt++;

                        String message = frameNumber + "|"
                                + bit + "|" + frames.get(i);

                        System.out.println("\nSEND: Frame " + frameNumber
                                + " | Bit " + bit
                                + " | Attempt " + attempt);

                        output.writeUTF(message);
                        output.flush();

                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            String type = parts[0];
                            int ackBit = Integer.parseInt(parts[1]);
                            int ackFrame = Integer.parseInt(parts[2]);

                            if (type.equals("ACK")
                                    && ackFrame == frameNumber
                                    && ackBit == bit) {

                                System.out.println("RECEIVED ACK "
                                        + ackBit + " for Frame "
                                        + ackFrame);

                                acknowledged = true;

                            } else {
                                System.out.println(
                                        "Invalid response. Retrying frame.");
                            }

                        } catch (SocketTimeoutException timeout) {
                            System.out.println(
                                    "TIMEOUT: No ACK received within 5 seconds.");
                            System.out.println(
                                    "Retransmitting Frame " + frameNumber);
                        }
                    }
                }

                System.out.println("\nTransmission complete.");
            }

        } catch (IOException | NumberFormatException error) {
            System.out.println("Client error: " + error.getMessage());
            System.out.println(
                    "Start ARQServer.java before running the client.");
        }
    }
}

4. Output
 


Experiment No. 6

1. Title
Write a program to simulate Go back N of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode. 

2. Theory
Go-Back-N ARQ
Go-Back-N Automatic Repeat reQuest (ARQ) is a sliding-window protocol designed to provide reliable data transmission. Unlike Stop-and-Wait ARQ, it allows the sender to send several frames consecutively without waiting for an acknowledgement after every frame, thereby improving communication efficiency.
In this protocol, the sender maintains a transmission window that specifies the maximum number of frames it can send before receiving acknowledgements. Each frame is assigned a sequence number, and the receiver acknowledges frames received in the correct order.
When a frame is lost or corrupted, the receiver discards the incorrect frame and subsequent out-of-order frames. If the sender does not receive the required acknowledgement before the timer expires, it retransmits the missing frame along with all subsequent unacknowledged frames. This process is the reason for the name Go-Back-N ARQ.
Working of Go-Back-N ARQ
1.	The sender transmits several frames according to the size of its sliding window.
2.	The receiver checks incoming frames and accepts them in sequence, sending acknowledgements for correctly received data.
3.	If a frame is missing or damaged, the receiver discards subsequent out-of-order frames.
4.	When the timer expires for the unacknowledged frame, the sender retransmits that frame and the following unacknowledged frames.
5.	As acknowledgements are received, the sender moves its window forward and sends additional frames.
Advantages
•	Improves transmission efficiency by allowing multiple frames to be sent before acknowledgements arrive.
•	Maintains reliable and ordered data delivery through error detection and retransmission.
•	Uses cumulative acknowledgements, reducing the need to acknowledge every frame individually.
•	Makes better use of the communication channel than Stop-and-Wait ARQ, especially when transmission delays are high.

3. Code 
GBNServer

import java.io.*;
import java.net.*;

public class GBNServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        boolean firstBatch = true;

        System.out.println("Go-Back-N ARQ Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT);
             Socket socket = serverSocket.accept();
             DataInputStream input = new DataInputStream(
                     socket.getInputStream());
             DataOutputStream output = new DataOutputStream(
                     socket.getOutputStream())) {

            System.out.println("Client connected!");

            int numberOfFrames = input.readInt();
            int windowSize = input.readInt();

            System.out.println("Total frames: " + numberOfFrames);
            System.out.println("Window size: " + windowSize);
            System.out.println("Demo mode: first batch of ACKs will be lost.");

            int expectedFrame = 1;
            int lastAcknowledged = 0;

            while (true) {

                String message = input.readUTF();

                if (message.equals("DONE")) {
                    System.out.println(
                            "\nClient confirmed transmission completion.");
                    break;
                }

                String[] parts = message.split("\\|", 4);

                int frameNumber = Integer.parseInt(parts[1]);
                int attempt = Integer.parseInt(parts[2]);
                String data = parts[3];

                System.out.println("\nReceived Frame " + frameNumber
                        + " | Attempt " + attempt + " | Data: " + data);

                if (frameNumber == expectedFrame) {

                    System.out.println("Frame accepted and delivered.");
                    lastAcknowledged = frameNumber;
                    expectedFrame++;

                } else if (frameNumber < expectedFrame) {

                    System.out.println(
                            "Duplicate frame detected. Not delivered again.");

                } else {

                    System.out.println("Out-of-order frame discarded.");
                    System.out.println("Expected Frame " + expectedFrame);
                }

                // Deliberately drop ACKs for the first transmission batch.
                if (firstBatch && attempt == 1) {

                    System.out.println("ACK " + lastAcknowledged
                            + " LOST!");

                } else {

                    output.writeUTF("ACK|" + lastAcknowledged);
                    output.flush();

                    System.out.println("Cumulative ACK "
                            + lastAcknowledged + " sent.");
                }

                // End forced-loss phase once retransmission begins.
                if (attempt > 1) {
                    firstBatch = false;
                }
            }

            System.out.println("All frames received successfully.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}

GBNClient

import java.io.*;
import java.net.*;
import java.util.*;

public class GBNClient {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int ACK_TIMEOUT_MS = 4000;

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Go-Back-N ARQ Client");

            System.out.print("Enter number of frames: ");
            int numberOfFrames = sc.nextInt();
            sc.nextLine();

            if (numberOfFrames < 1) {
                System.out.println("Number of frames must be positive.");
                return;
            }

            System.out.print("Enter number of sequence number bits (m): ");
            int m = sc.nextInt();
            sc.nextLine();

            if (m < 1 || m > 30) {
                System.out.println("Enter m between 1 and 30.");
                return;
            }

            int maxWindowSize = (1 << m) - 1;
            int windowSize = Math.min(numberOfFrames, maxWindowSize);

            System.out.println("Maximum window size (2^m - 1): "
                    + maxWindowSize);
            System.out.println("Calculated window size: " + windowSize);

            String[] frames = new String[numberOfFrames + 1];

            for (int i = 1; i <= numberOfFrames; i++) {
                System.out.print("Enter data for Frame " + i + ": ");
                frames[i] = sc.nextLine();
            }

            try (Socket socket = new Socket(HOST, PORT);
                 DataInputStream input = new DataInputStream(
                         socket.getInputStream());
                 DataOutputStream output = new DataOutputStream(
                         socket.getOutputStream())) {

                socket.setSoTimeout(ACK_TIMEOUT_MS);

                output.writeInt(numberOfFrames);
                output.writeInt(windowSize);
                output.flush();

                int base = 1;
                int[] attempts = new int[numberOfFrames + 1];

                while (base <= numberOfFrames) {

                    int windowEnd = Math.min(
                            base + windowSize - 1, numberOfFrames);

                    System.out.println("\nCurrent Window: "
                            + base + " to " + windowEnd);

                    // Send every outstanding frame in the window.
                    for (int i = base; i <= windowEnd; i++) {
                        attempts[i]++;

                        System.out.println("SEND: Frame " + i
                                + " | Attempt " + attempts[i]);

                        output.writeUTF("FRAME|" + i + "|"
                                + attempts[i] + "|" + frames[i]);
                    }
                    output.flush();

                    int highestACK = base - 1;

                    while (highestACK < windowEnd) {
                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            if (parts[0].equals("ACK")) {
                                int ack = Integer.parseInt(parts[1]);

                                System.out.println(
                                        "RECEIVED CUMULATIVE ACK " + ack);

                                if (ack > highestACK && ack <= numberOfFrames) {
                                    highestACK = ack;
                                }
                            }

                        } catch (SocketTimeoutException e) {
                            System.out.println(
                                    "TIMEOUT: ACK not received.");
                            break;
                        }
                    }

                    if (highestACK >= base) {
                        base = highestACK + 1;
                        System.out.println(
                                "Sliding window. New base: " + base);
                    } else {
                        System.out.println(
                                "No ACK received. Retransmitting from Frame "
                                        + base);
                    }
                }

                output.writeUTF("DONE");
                output.flush();

                System.out.println("\nTransmission complete.");
                System.out.println("All frames acknowledged.");
            }

        } catch (IOException | InputMismatchException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}


4. Output
   


Experiment No. 7

1. Title
Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode. 

2. Theory
Selective Repeat ARQ
Selective Repeat Automatic Repeat reQuest (ARQ) is a sliding-window protocol used in computer networks to provide reliable data transfer. It allows the sender to transmit several frames before receiving acknowledgements, while the receiver can process and store frames that arrive correctly, even when they are received out of order.
In this method, each frame is acknowledged separately. If a frame is lost or its acknowledgement is not received within the specified time, the sender retransmits only that particular frame instead of sending all the subsequent frames again. This reduces unnecessary transmissions and makes Selective Repeat ARQ more efficient than Go-Back-N ARQ in many situations.
Working of Selective Repeat ARQ
1.	The sender determines the window size and sends multiple frames within the permitted range.
2.	The receiver examines each incoming frame and stores correctly received frames, including those that arrive out of order.
3.	An individual acknowledgement (ACK) is sent for every correctly received frame.
4.	The sender keeps track of the acknowledgement status of each transmitted frame separately.
5.	If a frame remains unacknowledged after its timer expires, the sender retransmits only that frame.
6.	The receiver detects duplicate frames and acknowledges them again without passing duplicate data to the upper layer.
7.	The process continues until all frames have been received and acknowledged successfully.
Advantages
•	Retransmits only missing or unacknowledged frames, reducing unnecessary network traffic.
•	Allows correctly received out-of-order frames to be stored for later processing.
•	Uses individual acknowledgements to track the delivery status of each frame.
•	Generally provides better bandwidth utilization than Go-Back-N ARQ when transmission errors occur.
•	Improves communication efficiency by avoiding repeated transmission of frames that were already received correctly.

3. Code 
SRServer

import java.io.*;
import java.net.*;

public class SRServer {

    private static final int PORT = 5001;
    private static final int FRAME_TO_DROP_ACK = 2;

    public static void main(String[] args) {

        System.out.println("=== SELECTIVE REPEAT ARQ SERVER ===");
        System.out.println("Server started on port " + PORT);

        try (ServerSocket server = new ServerSocket(PORT);
             Socket socket = server.accept();
             DataInputStream input = new DataInputStream(
                     socket.getInputStream());
             DataOutputStream output = new DataOutputStream(
                     socket.getOutputStream())) {

            System.out.println("Client connected.");

            int n = input.readInt();
            int windowSize = input.readInt();

            System.out.println("Number of frames: " + n);
            System.out.println("Calculated window size: " + windowSize);
            System.out.println("Demo: ACK for Frame "
                    + FRAME_TO_DROP_ACK
                    + " will be lost on its first attempt.");

            boolean[] received = new boolean[n + 1];
            int framesReceived = 0;
            boolean ackLossSimulated = false;

            while (true) {

                String message = input.readUTF();

                if (message.equals("DONE")) {
                    System.out.println("\nClient finished transmission.");
                    break;
                }

                String[] parts = message.split("\\|", 3);
                int frame = Integer.parseInt(parts[0]);
                int attempt = Integer.parseInt(parts[1]);
                String data = parts[2];

                System.out.println("\nReceived Frame " + frame
                        + " | Attempt " + attempt
                        + " | Data: " + data);

                if (frame < 1 || frame > n) {
                    System.out.println("Invalid frame discarded.");
                    continue;
                }

                if (received[frame]) {
                    System.out.println(
                            "Duplicate frame detected; data not delivered again.");
                } else {
                    received[frame] = true;
                    framesReceived++;

                    System.out.println("Frame accepted and stored.");
                    System.out.println("Frames received: "
                            + framesReceived + "/" + n);
                }

                // Deliberately lose one ACK, exactly once.
                if (frame == FRAME_TO_DROP_ACK
                        && attempt == 1
                        && !ackLossSimulated) {

                    ackLossSimulated = true;
                    System.out.println(
                            "SIMULATED ACK LOSS: ACK " + frame
                                    + " was not sent!");

                } else {
                    output.writeUTF("ACK|" + frame);
                    output.flush();

                    System.out.println("Automatic ACK "
                            + frame + " sent.");
                }
            }

            System.out.println("\nAll frames received successfully.");
            System.out.println("Selective Repeat transmission complete.");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}

SRClient

import java.io.*;
import java.net.*;
import java.util.*;

public class SRClient {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5001;
    private static final int ACK_TIMEOUT_MS = 4000;

    public static void main(String[] args) {

        try (BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))) {

            System.out.println("=== SELECTIVE REPEAT ARQ CLIENT ===");

            System.out.print("Enter number of frames: ");
            int n = Integer.parseInt(keyboard.readLine());

            System.out.print("Enter sequence number bits (m): ");
            int m = Integer.parseInt(keyboard.readLine());

            if (n < 1 || m < 1 || m > 30) {
                System.out.println("Invalid input.");
                return;
            }

            int maxWindow = 1 << (m - 1);
            int windowSize = Math.min(n, maxWindow);

            System.out.println("Maximum window size (2^(m-1)): "
                    + maxWindow);
            System.out.println("Calculated window size: " + windowSize);

            String[] data = new String[n + 1];

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter data for Frame " + i + ": ");
                data[i] = keyboard.readLine();
            }

            try (Socket socket = new Socket(HOST, PORT);
                 DataInputStream input = new DataInputStream(
                         socket.getInputStream());
                 DataOutputStream output = new DataOutputStream(
                         socket.getOutputStream())) {

                output.writeInt(n);
                output.writeInt(windowSize);
                output.flush();

                boolean[] acked = new boolean[n + 1];
                int[] attempts = new int[n + 1];
                int base = 1;

                while (base <= n) {

                    int end = Math.min(base + windowSize - 1, n);

                    System.out.println("\nCurrent Window: "
                            + base + " to " + end);

                    for (int i = base; i <= end; i++) {
                        if (!acked[i]) {
                            attempts[i]++;

                            System.out.println("SEND Frame " + i
                                    + " | Attempt " + attempts[i]);

                            output.writeUTF(i + "|" + attempts[i]
                                    + "|" + data[i]);
                        }
                    }
                    output.flush();

                    socket.setSoTimeout(ACK_TIMEOUT_MS);
                    long start = System.currentTimeMillis();

                    while (System.currentTimeMillis() - start
                            < ACK_TIMEOUT_MS) {
                        try {
                            String reply = input.readUTF();
                            String[] parts = reply.split("\\|");

                            if (parts.length == 2
                                    && parts[0].equals("ACK")) {
                                int ack = Integer.parseInt(parts[1]);

                                if (ack >= 1 && ack <= n) {
                                    if (!acked[ack]) {
                                        acked[ack] = true;
                                        System.out.println(
                                                "RECEIVED ACK " + ack);
                                    } else {
                                        System.out.println(
                                                "Duplicate ACK " + ack);
                                    }
                                }
                            }

                            boolean complete = true;
                            for (int i = base; i <= end; i++) {
                                if (!acked[i]) {
                                    complete = false;
                                    break;
                                }
                            }
                            if (complete) {
                                break;
                            }

                        } catch (SocketTimeoutException e) {
                            break;
                        }
                    }

                    for (int i = base; i <= end; i++) {
                        if (!acked[i]) {
                            System.out.println("TIMEOUT: Frame " + i
                                    + " has no ACK.");
                            System.out.println(
                                    "Selective Repeat: only Frame "
                                            + i + " will be retransmitted.");
                        }
                    }

                    while (base <= n && acked[base]) {
                        base++;
                    }
                }

                output.writeUTF("DONE");
                output.flush();

                System.out.println("\nTransmission complete.");
                System.out.println("All frames acknowledged.");
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}


4. Output
  


Experiment No. 8

1. Title
Dynamic Routing Deployment via Single-Area OSPFv2.

2. Theory
OSPF (Open Shortest Path First)
Open Shortest Path First (OSPF) is a link-state routing protocol used to determine the most suitable path for sending packets within an Autonomous System (AS). OSPF version 2, also called OSPFv2, is commonly used for routing IPv4 traffic.
Unlike distance-vector protocols, OSPF routers exchange link-state information to learn the network structure. Each router maintains a link-state database and applies Dijkstra’s Shortest Path First (SPF) algorithm to calculate the best routes. The selection is based mainly on the cost assigned to network links.
Working of OSPF
1.	Neighbor discovery: Routers send Hello packets to identify and establish relationships with neighboring routers.
2.	Link-state exchange: Routers share information about their connected links and network conditions.
3.	Database creation: Each router builds a link-state database that describes the network topology within its area.
4.	Shortest-path calculation: Dijkstra’s SPF algorithm is used to determine the lowest-cost paths to destination networks.
5.	Routing table update: The calculated best routes are added to the routing table and used to forward data packets.
Advantages
•	Converges quickly when network connections or topology change.
•	Works effectively in large networks with multiple routers.
•	Calculates loop-free shortest paths when the protocol is correctly configured and converged.
•	Supports classless addressing and Variable Length Subnet Masking (VLSM).
•	Selects routes using link cost rather than relying only on hop count.
•	Supports hierarchical network design through areas, making network management more organized.

3. Code 
1. Router0 Configuration
enable
configure terminal
hostname Router0
interface gigabitEthernet 0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
exit
interface gigabitEthernet 0/1
ip address 10.0.0.1 255.255.255.252
no shutdown
exit
configure terminal
router ospf 1
network 192.168.10.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
end

2. Router1 Configuration
enable
configure terminal
hostname Router1
interface gigabitEthernet 0/0
ip address 192.168.20.1 255.255.255.0
no shutdown
exit
interface gigabitEthernet 0/1
ip address 10.0.0.2 255.255.255.252
no shutdown
exit
configure terminal
router ospf 1
network 192.168.20.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
end
3. PC0 IP Configuration
Configure through PC0 → Desktop → IP Configuration → Static. These are GUI settings, not CLI commands.
Setting	Value
IPv4 Address	192.168.10.2
Subnet Mask	255.255.255.0
Default Gateway	192.168.10.1
DNS Server	Leave blank
4. PC1 IP Configuration
Configure through PC1 → Desktop → IP Configuration → Static.
Setting	Value
IPv4 Address	192.168.20.2
Subnet Mask	255.255.255.0
Default Gateway	192.168.20.1
DNS Server	Leave blank
5. Verification Commands
mode (Router#).
-	Check interface addresses — on both routers
show ip interface brief
-	Check OSPF neighbors — on Router1
show ip ospf neighbor


4.	Output
 

 


Experiment No. 9

1. Title
Dynamic Routing Deployment via RIP.

THEORY
Routing Information Protocol (RIP) is a distance-vector routing protocol used by routers to exchange routing information and determine the best path for forwarding data packets between different networks.
RIP uses hop count as its routing metric. A hop represents a router crossed by a packet while travelling towards its destination. RIP selects the route with the lowest hop count as the best route. The maximum permitted hop count is 15; a distance of 16 is considered unreachable.
RIP uses the Bellman-Ford algorithm to calculate routes. It periodically shares routing information with neighbouring routers so that they can update their routing tables when network conditions change.
RIP supports two versions:
•	RIPv1: A classful routing protocol that does not support subnet masks in routing updates.
•	RIPv2: A classless routing protocol that supports subnet masks, Variable Length Subnet Masking (VLSM), and authentication.
RIPv2 uses UDP port 520 for routing updates. Its default administrative distance is 120.
In this experiment, three routers are connected in a triangular topology with two switches and two PCs. IP addresses are assigned to all router interfaces and PCs. RIP version 2 is configured on the routers to exchange routing information and enable communication between the PCs. The routing tables and connectivity are verified using routing commands and the ping utility.
CODE
1. Router Interface Configuration
Router R1
enable
configure terminal
hostname R1

interface gigabitEthernet 0/0
ip address 10.0.12.1 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.13.1 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 192.168.1.1 255.255.255.0
no shutdown
exit

end
Router R2
enable
configure terminal
hostname R2

interface gigabitEthernet 0/0
ip address 10.0.12.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.23.1 255.255.255.252
no shutdown
exit

end
Router R3
enable
configure terminal
hostname R3

interface gigabitEthernet 0/0
ip address 10.0.23.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.13.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 192.168.2.1 255.255.255.0
no shutdown
exit

end
2. RIP Configuration
Router R1
enable
configure terminal
router rip
version 2
no auto-summary
network 10.0.0.0
network 192.168.1.0
end
Router R2
enable
configure terminal
router rip
version 2
no auto-summary
network 10.0.0.0
end
Router R3
enable
configure terminal
router rip
version 2
no auto-summary
network 10.0.0.0
network 192.168.2.0
end
3. PC IP Configuration
Device	IP Address	Subnet Mask	Default Gateway
PC0	192.168.1.2	255.255.255.0	192.168.1.1
PC1	192.168.2.2	255.255.255.0	192.168.2.1
Configure these values under Desktop → IP Configuration on each PC.
4. Verification Commands
Run the following commands on the routers to verify the configuration:
show ip route
show ip protocols
To test communication, open PC0 → Desktop → Command Prompt and enter:
ping 192.168.2.2

4.Output  



Experiment No. 10

1. Title
Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 
1)	Say Hello to Each other  
2)	File transfer  
2. Theory
Transmission Control Protocol (TCP) is a transport-layer protocol that establishes a connection between two devices before exchanging data. It ensures reliable communication by delivering data in the correct order and detecting transmission errors.
Berkeley sockets are a programming interface used to establish communication between applications over a network. In Java, TCP communication can be implemented using the Socket class for the client and the ServerSocket class for the server.
Working
1.	The server creates a ServerSocket on a specified port and waits for incoming connection requests.
2.	The client establishes a connection by creating a Socket using the server's IP address and port number.
3.	The server accepts the client's request through the accept() method.
4.	The client transfers messages to the server through an output stream.
5.	The server reads the incoming messages, processes them, and sends the appropriate response to the client.
6.	The exchange continues until the client sends the command "stop", which indicates that the communication should end.
7.	Both the client and server close their sockets and associated streams to release network resources.
Advantages of TCP
•	Provides reliable delivery of data between connected devices.
•	Maintains the correct order of transmitted data.
•	Detects errors and retransmits lost data when required.
•	Uses flow control to manage the rate of data transmission.
•	Implements congestion control to help prevent network overload.
Applications
•	Communication between client and server applications.
•	Transferring files between computers.
•	Accessing websites through HTTP and HTTPS.
•	Sending and receiving emails.
•	Remote login and administration services.

3. Code 
a. Say Hello to Each Other 

ServerTCP
import java.net.*;
import java.io.*;  

public class ServerTCP {
    public static void main(String args[])throws Exception{  
        ServerSocket ss=new ServerSocket(3333);  
        Socket s=ss.accept();  
        DataInputStream din=new DataInputStream(s.getInputStream());  
        DataOutputStream dout=new DataOutputStream(s.getOutputStream());  
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));  
          
        String str="",str2="";  
        while(!str.equals("stop")){  
            str=din.readUTF();  
            System.out.println("client says: "+str);  
            str2=br.readLine();  
            dout.writeUTF(str2);  
            dout.flush();  
        }  
        din.close();  
        s.close();  
        ss.close();  
    }}   

ClientTCP
import java.net.*;
import java.io.*;  

public class ClientTCP {

    public static void main(String args[])throws Exception{  
        Socket s=new Socket("127.0.0.1",3333);  
        DataInputStream din=new DataInputStream(s.getInputStream());  
        DataOutputStream dout=new DataOutputStream(s.getOutputStream());  
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));  
          
        String str="",str2="";  
        while(!str.equals("stop")){  
            str=br.readLine();  
            dout.writeUTF(str);  
            dout.flush();  
            str2=din.readUTF();  
            System.out.println("Server says: "+str2);  
        }  
      
        dout.close();  
        s.close();  
    }}

4. Output
a. Say Hello to Each Other 
 

3. Code
b. File Transfer
fileServerTCP
import java.net.*;
import java.io.*;

public class fileServerTCP {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(3333);

        System.out.println("Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());

        String fileName = din.readUTF();

        System.out.println("Receiving file: " + fileName);

        FileOutputStream fos = new FileOutputStream("received_" + fileName);

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = din.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
        din.close();
        s.close();
        ss.close();

        System.out.println("File received successfully!");
        System.out.println("Saved as: received_" + fileName);
    }
}

fileClientTCP
import java.net.*;
import java.io.*;

public class fileClientTCP {

    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter file name: ");
        String fileName = br.readLine();

        FileInputStream fis = new FileInputStream(fileName);

        dout.writeUTF(fileName);
        dout.flush();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            dout.write(buffer, 0, bytesRead);
        }

        dout.flush();

        fis.close();
        dout.close();
        s.close();

        System.out.println("File sent successfully!");
    }
}

4. Output
b. File Transfer
 


Experiment No. 11

1. Title
Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 
1)	Calculator (Arithmetic) 
2)	Calculator (Trigonometry) 

2. Theory
TCP (Transmission Control Protocol) is a connection-oriented transport layer protocol that provides reliable and ordered data transmission between a client and a server.
Socket programming allows two programs to communicate over a network. In Java, ServerSocket waits for client connections, while Socket establishes a connection between the client and server.
In this practical, the client sends a mathematical operation and its operands to the server. The server processes the request, performs the calculation, and sends the result back to the client using TCP communication.

Types of operations
Arithmetic operations
•	Addition: a+b
•	Subtraction: a-b
•	Multiplication: a * b
•	Division: a/b
•	Modulus: a mod b
Trigonometric operations
•	Sine: sin(theta)
•	Cosine: cos(theta)
•	Tangent: tan(theta)
In Java, these functions are available through the Math class, such as Math.sin(), Math.cos() and Math.tan(). Java's trigonometric methods accept angles in radians, so degrees must be converted using Math.toRadians() if the user enters degrees.

Working
1.	The server starts and listens on a specified port.
2.	The client connects to the server using its IP address and port number.
3.	The client enters an operation and the required number or numbers.
4.	The request is transmitted to the server through the TCP connection.
5.	The server performs the requested calculation.
6.	The result is sent back to the client.
7.	The client displays the result, and the connection is closed when communication is complete.

3. Code 
a. Calculator (Arithmetic) 
arithmeticServerTCP
import java.net.*;
import java.io.*;

public class arithmeticServerTCP {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(3333);

        System.out.println("Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        double num1 = din.readDouble();
        double num2 = din.readDouble();
        String operator = din.readUTF();

        System.out.println("Received from client:");
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println("Operator: " + operator);

        double result = 0;

        if (operator.equals("+")) {
            result = num1 + num2;
        }
        else if (operator.equals("-")) {
            result = num1 - num2;
        }
        else if (operator.equals("*")) {
            result = num1 * num2;
        }
        else if (operator.equals("/")) {
            result = num1 / num2;
        }

        System.out.println("Performing calculation...");
        System.out.println("Result = " + result);

        dout.writeDouble(result);
        dout.flush();

        System.out.println("Result sent to client.");

        din.close();
        dout.close();
        s.close();
        ss.close();
    }
}

arithmeticClientTCP
import java.net.*;
import java.io.*;

public class arithmeticClientTCP {

    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter first number: ");
        double num1 = Double.parseDouble(br.readLine());

        System.out.print("Enter second number: ");
        double num2 = Double.parseDouble(br.readLine());

        System.out.print("Enter operator (+, -, *, /): ");
        String operator = br.readLine();

        dout.writeDouble(num1);
        dout.writeDouble(num2);
        dout.writeUTF(operator);
        dout.flush();

        double result = din.readDouble();

        System.out.println("Result: " + result);

        din.close();
        dout.close();
        s.close();
    }
}

4. Output
a. Calculator (Arithmetic) 
   

3. Code 
b. Calculator (Trigonometry) 
trigoServerTCP
import java.net.*;
import java.io.*;

public class trigoServerTCP {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(3333);

        System.out.println("Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        String function = din.readUTF();
        double angle = din.readDouble();

        System.out.println("Received from client:");
        System.out.println("Function: " + function);
        System.out.println("Angle: " + angle);

        double radians = Math.toRadians(angle);
        double result = 0;

        if (function.equals("sin")) {
            result = Math.sin(radians);
        }
        else if (function.equals("cos")) {
            result = Math.cos(radians);
        }
        else if (function.equals("tan")) {
            result = Math.tan(radians);
        }

        System.out.println("Performing calculation...");
        System.out.println("Result = " + result);

        dout.writeDouble(result);
        dout.flush();

        System.out.println("Result sent to client.");

        din.close();
        dout.close();
        s.close();
        ss.close();
    }
}

trigoClientTCP
import java.net.*;
import java.io.*;

public class trigoClientTCP {

    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter function (sin/cos/tan): ");
        String function = br.readLine();

        System.out.print("Enter angle in degrees: ");
        double angle = Double.parseDouble(br.readLine());

        dout.writeUTF(function);
        dout.writeDouble(angle);
        dout.flush();

        double result = din.readDouble();

        System.out.println("Result: " + function + "(" + angle + ") = " + result);

        din.close();
        dout.close();
        s.close();
    }
}

4. Output
b. Calculator (Trigonometry) 
 


Experiment No. 12

1. Title
Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
a.	Audio file transfer
b.	Video file transfer

2. Theory
TCP (Transmission Control Protocol) is a connection-oriented transport layer protocol that provides reliable and ordered delivery of data between two devices. It ensures that data reaches the destination correctly and retransmits lost data when necessary.
Socket programming allows a client and server to communicate over a network. In Java, the Socket class is used by the client to establish a connection, while the ServerSocket class listens for incoming client connections.
In this practical, the client selects an audio or video file and sends it to the server through a TCP connection. The server receives the file as a sequence of bytes and saves it at the destination.

Working
1.	The server creates a ServerSocket and waits for a client connection.
2.	The client establishes a TCP connection with the server.
3.	The client selects an audio or video file for transfer.
4.	The file is read as bytes and transmitted through the socket's output stream.
5.	The server receives the bytes through its input stream.
6.	The server writes the received bytes into a new file.
7.	The connection is closed after the transfer is complete.

Advantages
•	TCP provides reliable data transfer.
•	Audio and video files can be transferred without losing data due to transmission errors.
•	Files of different sizes and formats can be transferred.
•	The client and server can run on separate computers connected over a network.

Applications
•	Sharing audio and video files.
•	Transferring multimedia files between computers.
•	Uploading and downloading media files.
•	Transferring recorded audio and video over a network.

3. Code 
a. Audio File Transfer
AudioServerTCP

import java.net.*;
import java.io.*;

public class AudioServerTCP {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(3333);
        System.out.println("Audio Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        InputStream in = s.getInputStream();
        FileOutputStream fos =
            new FileOutputStream("received_audio.mp3");

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = in.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
        s.close();
        ss.close();

        System.out.println("Audio received successfully!");
        System.out.println("Saved as received_audio.mp3");
    }
}

AudioClientTCP

import java.net.*;
import java.io.*;

public class AudioClientTCP {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("127.0.0.1", 3333);

        System.out.print("Enter audio file path: ");
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        String path = br.readLine();
        File file = new File(path);

        if (!file.isFile()) {
            System.out.println("Audio file not found!");
            s.close();
            return;
        }

        FileInputStream fis = new FileInputStream(file);
        OutputStream out = s.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.flush();
        s.shutdownOutput();

        System.out.println("Audio sent successfully!");

        fis.close();
        s.close();
    }
}

4. Output 
a. Audio File Transfer
 

3. Code 
b. Video File Transfer
VideoServerTCP

import java.net.*;
import java.io.*;

public class VideoServerTCP {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(3334);
        System.out.println("Video Server started...");
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        InputStream in = s.getInputStream();
        FileOutputStream fos =
            new FileOutputStream("received_video.mp4");

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = in.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        fos.close();
        s.close();
        ss.close();

        System.out.println("Video received successfully!");
        System.out.println("Saved as received_video.mp4");
    }
}

VideoClientTCP

import java.net.*;
import java.io.*;

public class VideoClientTCP {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("127.0.0.1", 3334);

        System.out.print("Enter video file path: ");
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        String path = br.readLine();
        File file = new File(path);

        if (!file.isFile()) {
            System.out.println("Video file not found!");
            s.close();
            return;
        }

        FileInputStream fis = new FileInputStream(file);
        OutputStream out = s.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.flush();
        s.shutdownOutput();

        System.out.println("Video sent successfully!");

        fis.close();
        s.close();
    }
}


4. Output 
b. Video File Transfer
 


Experiment No. 13

1. Title
Write a program using UDP Berkeley Sockets for wired/wireless network to enable file transfer (Script, Text, Audio and Video one file each) between two machines. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool in peer to peer mode.  

2. Theory
UDP (User Datagram Protocol)
User Datagram Protocol (UDP) is a connectionless protocol that operates at the transport layer of the TCP/IP model. It transfers data in the form of small units called datagrams without establishing a connection between the sender and receiver. Unlike TCP, UDP does not guarantee successful delivery, correct ordering, or automatic retransmission of lost packets.
In Java, network communication using UDP can be implemented with the DatagramSocket and DatagramPacket classes. The DatagramSocket class is responsible for sending and receiving packets, while DatagramPacket stores the data along with the destination or sender's network information.
In this practical, the sender divides the data into smaller packets and transmits them to the receiver using UDP. The receiver collects the incoming packets and processes the received information. If the application requires the original data to be reconstructed in the correct order, additional logic may be needed to manage missing or out-of-order packets.
Working
1.	The sender initializes a DatagramSocket to transmit data.
2.	The required text or multimedia content is read for transmission.
3.	The data is separated into smaller packets according to the application's requirements.
4.	Each packet is prepared using DatagramPacket and sent to the receiver's IP address and port number.
5.	The receiver creates its own DatagramSocket and waits for incoming packets.
6.	When a packet arrives, the receiver extracts its contents and processes the data.
7.	The received information is displayed or stored in a file, depending on the application.
Advantages
•	Provides fast communication with minimal protocol overhead.
•	Sends data without requiring connection establishment.
•	Suitable for applications where low delay is important.
•	Supports broadcast and multicast communication where permitted by the network and application.
Applications
•	Live audio and video streaming.
•	Multiplayer online gaming.
•	Domain Name System (DNS) queries.
•	Voice over Internet Protocol (VoIP) and video calls.
•	Applications that require lightweight and rapid data transmission.

3. Code 
UDPFileReceiver

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPFileReceiver {
    private static final int PORT = 5000;
    private static final int BUFFER_SIZE = 1500;

    public static void main(String[] args) {
        FileOutputStream output = null;

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Receiver started on port " + PORT);
            System.out.println("Waiting for sender...");

            InetAddress senderAddress = null;
            int senderPort = -1;

            // Receive filename
            DatagramPacket packet = receive(socket, BUFFER_SIZE);
            senderAddress = packet.getAddress();
            senderPort = packet.getPort();

            String message = new String(packet.getData(), 0,
                    packet.getLength(), StandardCharsets.UTF_8);

            if (!message.startsWith("FILE:")) {
                throw new IOException("Expected filename.");
            }

            String fileName = new File(message.substring(5)).getName();
            acknowledge(socket, senderAddress, senderPort);
            System.out.println("File: " + fileName);

            // Receive file size
            packet = receive(socket, BUFFER_SIZE);
            message = new String(packet.getData(), 0,
                    packet.getLength(), StandardCharsets.UTF_8);

            if (!message.startsWith("SIZE:")) {
                throw new IOException("Expected file size.");
            }

            long expectedSize = Long.parseLong(message.substring(5));
            acknowledge(socket, senderAddress, senderPort);

            File folder = new File("received_files");
            if (!folder.exists() && !folder.mkdirs()) {
                throw new IOException("Could not create output folder.");
            }

            File destination = new File(folder, fileName);
            output = new FileOutputStream(destination);

            long totalReceived = 0;
            int expectedSequence = 0;

            while (true) {
                packet = receive(socket, BUFFER_SIZE);
                message = new String(packet.getData(), 0,
                        packet.getLength(), StandardCharsets.UTF_8);

                if ("END".equals(message)) {
                    acknowledge(socket, senderAddress, senderPort);
                    break;
                }

                DataInputStream data = new DataInputStream(
                        new ByteArrayInputStream(
                                packet.getData(), 0, packet.getLength()));

                int sequence = data.readInt();
                int payloadLength = packet.getLength() - 4;

                if (sequence == expectedSequence) {
                    output.write(packet.getData(), 4, payloadLength);
                    totalReceived += payloadLength;
                    expectedSequence++;
                    System.out.println("Received " + totalReceived
                            + "/" + expectedSize + " bytes");
                }

                // ACK the last accepted packet; duplicate packets are not written twice.
                int acknowledgedSequence = expectedSequence - 1;
                byte[] ackData = String.valueOf(acknowledgedSequence)
                        .getBytes(StandardCharsets.UTF_8);

                DatagramPacket ack = new DatagramPacket(
                        ackData, ackData.length, senderAddress, senderPort);
                socket.send(ack);
            }

            output.close();
            output = null;

            if (totalReceived != expectedSize) {
                System.out.println("WARNING: Expected " + expectedSize
                        + " bytes but received " + totalReceived + ".");
            } else {
                System.out.println("File received successfully!");
            }

            System.out.println("Saved at: " + destination.getAbsolutePath());

        } catch (IOException | NumberFormatException e) {
            System.out.println("Receiver error: " + e.getMessage());
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static DatagramPacket receive(DatagramSocket socket, int size)
            throws IOException {
        byte[] buffer = new byte[size];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        return packet;
    }

    private static void acknowledge(DatagramSocket socket,
                                    InetAddress address, int port)
            throws IOException {
        byte[] ackData = "ACK".getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(ackData, ackData.length, address, port));
    }
}

UDPFileSender

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class UDPFileSender {
    private static final String RECEIVER_IP = "127.0.0.1";
    private static final int PORT = 5000;
    private static final int CHUNK_SIZE = 1000;
    private static final int TIMEOUT = 1000;
    private static final int MAX_RETRIES = 10;

    public static void main(String[] args) {
        String filePath = "D:\\desktop\\cn\\sample_img2.jpg";
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("File not found: " + filePath);
            return;
        }

        try (DatagramSocket socket = new DatagramSocket();
             FileInputStream input = new FileInputStream(file)) {

            socket.setSoTimeout(TIMEOUT);
            InetAddress address = InetAddress.getByName(RECEIVER_IP);

            sendAndWait(socket, address,
                    ("FILE:" + file.getName()).getBytes(StandardCharsets.UTF_8));

            sendAndWait(socket, address,
                    ("SIZE:" + file.length()).getBytes(StandardCharsets.UTF_8));

            byte[] buffer = new byte[CHUNK_SIZE];
            int count;
            int sequence = 0;
            long total = 0;

            while ((count = input.read(buffer)) != -1) {
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                DataOutputStream data = new DataOutputStream(bytes);

                data.writeInt(sequence);
                data.write(buffer, 0, count);

                sendAndWait(socket, address, bytes.toByteArray());

                total += count;
                sequence++;

                System.out.println("Sent " + total + "/" + file.length() + " bytes");
            }

            sendAndWait(socket, address, "END".getBytes(StandardCharsets.UTF_8));
            System.out.println("File sent successfully!");

        } catch (IOException e) {
            System.out.println("Sender error: " + e.getMessage());
        }
    }

    private static void sendAndWait(DatagramSocket socket,
                                    InetAddress address, byte[] bytes)
            throws IOException {

        DatagramPacket packet =
                new DatagramPacket(bytes, bytes.length, address, PORT);

        byte[] ackBuffer = new byte[100];

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            socket.send(packet);

            try {
                DatagramPacket ack =
                        new DatagramPacket(ackBuffer, ackBuffer.length);
                socket.receive(ack);
                return;
            } catch (SocketTimeoutException e) {
                System.out.println("Retry " + attempt + "...");
            }
        }

        throw new IOException("No ACK received after retries.");
    }
}

4. Output
  


Experiment No. 14

1. Title
Analyze packet formats of Ethernet, IP, TCP and UDP captured using Wireshark/Fiddler for traffic analysis in peer-to-peer mode for wired and wireless networks.
2. Theory
Network traffic analysis is the process of capturing and examining data packets transmitted between devices over a network. Wireshark is an open-source network protocol analyzer used to capture packets, inspect protocol headers, identify communication patterns, troubleshoot network problems, and investigate potential security threats. It displays captured packets along with their source, destination, protocol, length, and detailed header information.
In a network, data passes through multiple protocol layers. Ethernet operates at the Data Link Layer, IP operates at the Network Layer, and TCP and UDP operate at the Transport Layer. Wireshark allows these protocol headers to be examined individually by selecting a packet and expanding its protocol details.
Ethernet Frame Format: Ethernet is commonly used in wired local area networks. An Ethernet II frame contains a destination MAC address (6 bytes), source MAC address (6 bytes), EtherType field (2 bytes), payload (usually 46–1500 bytes for standard Ethernet frames), and Frame Check Sequence (4 bytes). The EtherType field identifies the encapsulated protocol, such as IPv4 or IPv6. MAC addresses identify devices at the Data Link Layer. The preamble and Start Frame Delimiter are transmitted on the physical medium but are generally not included in Wireshark's captured Ethernet frame.
IP Packet Format: The Internet Protocol provides logical addressing and routing between devices. An IPv4 header contains the version, header length, Type of Service or Differentiated Services field, total length, identification, flags, fragment offset, Time to Live (TTL), protocol number, header checksum, source IP address, and destination IP address. The minimum IPv4 header size is 20 bytes. The protocol number identifies the upper-layer protocol, such as TCP or UDP. IP enables communication across different networks.
TCP Segment Format: Transmission Control Protocol (TCP) provides reliable, connection-oriented communication. Its header contains source port, destination port, sequence number, acknowledgment number, header length, control flags, window size, checksum, urgent pointer, and optional fields. The minimum TCP header size is 20 bytes. TCP uses acknowledgments, sequence numbers, retransmissions, and flow control to ensure reliable delivery. The SYN, ACK, FIN, and RST flags help establish, maintain, and terminate connections.
UDP Datagram Format: User Datagram Protocol (UDP) provides connectionless communication with low overhead. Its header consists of source port, destination port, length, and checksum, with each field occupying 2 bytes. Therefore, the UDP header is 8 bytes long. Unlike TCP, UDP does not establish a connection or guarantee delivery, ordering, or retransmission. It is commonly used for DNS queries, streaming, voice communication, and other delay-sensitive applications.
In peer-to-peer (P2P) networking, devices communicate directly with one another without necessarily relying on a central server for the exchange of data. In wired networks, Ethernet frames can be captured through a suitable network interface. In wireless networks, Wi-Fi uses IEEE 802.11 frames at the link layer; depending on the capture method, Wireshark may display 802.11 headers or packets presented as Ethernet-like frames. A monitor-mode wireless capture can reveal additional wireless frame information.
During this experiment, Wireshark is used to capture network traffic and inspect Ethernet or Wi-Fi, IP, TCP, and UDP headers. Display filters help isolate specific protocols. The packet details and packet bytes panes reveal header fields and their values, making it possible to understand packet encapsulation, addressing, transport communication, and differences between wired and wireless traffic. 
1.	Analyze the Ethernet Frame
Field	Recorded Information
Destination MAC	00:17:7c:f2:c0:b8
Source MAC	10:6f:d9:0c:83:f3
Type	IPv6 (0x86dd)
Frame length	246 bytes (1968 bits)
 
2.	Analyze the IP Packet
Field	Recorded Information
Version	4 (IPv4)
Header Length	24 bytes
Total Length	32 bytes
Identification	0xdee7 (57063)
Flags	0x0 (no fragmentation flags set)
Fragment Offset	0
TTL	1
Protocol	IGMP (2)
Header Checksum	0xa348 (unverified)
Source IP	192.168.1.3
Destination IP	224.0.0.252
 

3.	Analyze the TCP Segment
Field	Recorded Information
Source Port	47866
Destination Port	443
Sequence Number	29 (relative)
Acknowledgment Number	25 (relative)
Header Length	20 bytes
Flags	PSH, ACK (Push and Acknowledgment)
Window Size	255 bytes
Checksum	0x77c7 (unverified)
   

4.	Analyze the UDP Datagram

Field	Recorded Information
Source Port	57392
Destination Port	3478
Length	929 bytes
Checksum	0xf34c (unverified)
 
5.	Wired and Wireless Network Comparison 
(Ethernet – from virtual adapter)
Parameter	Wired Network	Wireless Network
Link-layer frame	Ethernet II	Ethernet II
Addressing	MAC addresses: Source 0a:00:27:00:00:15, Destination 01:00:5e:7f:ff:fa	MAC addresses: Source 0a:00:27:00:00:15, Destination 33:33:00:00:00:16
Transmission medium	Ethernet cable	Radio waves
IP protocol	IPv4	IPv6
Transport protocols	UDP (Source port 63909, Destination port 1900)	ICMPv6 (Multicast Listener Report)
Packet analysis	Ethernet II → IPv4 → UDP → SSDP	Ethernet II → IPv6 → Hop-by-Hop Options → ICMPv6
  








Experiment No. 15

1. Title
Implement Subnetting and Test IP Addressing Schemes Using Cisco Packet Tracer.
2. Theory
Subnetting is a networking technique used to divide a large network into smaller logical networks called subnets. It helps in efficient IP address allocation, reduces unnecessary network traffic, and makes network management easier.
In this experiment, the network 192.168.10.0/24 is divided into four subnets using the subnet mask 255.255.255.192 (/26). Two bits are borrowed from the host portion of the IP address, resulting in \(2^2 = 4\) subnets. Each subnet contains 64 total IP addresses, of which 62 are usable for devices. One address is reserved for the network ID and one for the broadcast address.
Subnetting calculation:
•	Original network: 192.168.10.0/24
•	New subnet mask: 255.255.255.192 (/26)
•	Bits borrowed: 2
•	Number of subnets: \(2^2 = 4\)
•	Host bits remaining: 6
•	Total addresses per subnet: \(2^6 = 64\)
•	Usable host addresses per subnet: \(64 - 2 = 62\)
•	Block size: 64
3. Subnet Table
Subnet	Network Address	Usable Host Range	Broadcast Address
1	192.168.10.0/26	192.168.10.1 – 192.168.10.62	192.168.10.63
2	192.168.10.64/26	192.168.10.65 – 192.168.10.126	192.168.10.127
3	192.168.10.128/26	192.168.10.129 – 192.168.10.190	192.168.10.191
4	192.168.10.192/26	192.168.10.193 – 192.168.10.254	192.168.10.255
4. Network Topology
The network consists of one Cisco 1941 router, two Cisco 2960 switches, and four PCs. Each switch connects two PCs to one router interface. The router is responsible for forwarding packets between the two configured subnets.
Devices used:
Device	Quantity
Cisco 1941 Router	1
Cisco 2960 Switch	2
PCs	4
Copper Straight-Through Cables	6
5. IP Addressing Table
The first two subnets are used in the practical implementation.
Device	Interface	IP Address	Subnet Mask	Default Gateway
Router0	GigabitEthernet0/0	192.168.10.1	255.255.255.192	Not applicable
Router0	GigabitEthernet0/1	192.168.10.65	255.255.255.192	Not applicable
PC0	FastEthernet0	192.168.10.2	255.255.255.192	192.168.10.1
PC1	FastEthernet0	192.168.10.3	255.255.255.192	192.168.10.1
PC2	FastEthernet0	192.168.10.66	255.255.255.192	192.168.10.65
PC3	FastEthernet0	192.168.10.67	255.255.255.192	192.168.10.65
6. Router Configuration Commands
The router interfaces are configured with IP addresses belonging to two different subnets. The no shutdown command activates each interface.
enable
configure terminal

interface gigabitEthernet 0/0
ip address 192.168.10.1 255.255.255.192
no shutdown
exit

interface gigabitEthernet 0/1
ip address 192.168.10.65 255.255.255.192
no shutdown
exit

end
show ip interface brief
The show ip interface brief command displays the router interfaces, their IP addresses, and their operational status.
7. Connectivity Testing
The ping command is used to check whether devices can communicate with one another.
Test	Source Device	Destination IP Address	Purpose
1	PC0	192.168.10.3	Test communication within Subnet 1
2	PC0	192.168.10.66	Test communication between Subnet 1 and Subnet 2
3	PC2	192.168.10.67	Test communication within Subnet 2
Successful ping replies indicate that the devices are reachable. The first and third tests check communication within the same subnet, while the second test checks communication through the router between different subnets.
 
4. Output
  


Experiment No. 16

1. Title
Write a program for DNS lookup. Given an IP address as input, it should return URL and vice Versa.

2. Theory
DNS (Domain Name System)
The Domain Name System (DNS) is a distributed naming system that helps computers find network resources by converting domain names into IP addresses. Since numerical IP addresses are difficult to remember, DNS allows users to access websites through easy-to-read names such as www.google.com.
DNS operates through a hierarchy of servers that store and provide information about domain names. It also supports reverse lookups, which can help identify a hostname associated with an IP address.
a. Forward DNS Lookup (Domain Name to IP Address)
A forward DNS lookup finds the IP address linked to a particular domain name. When a user enters a website address in a browser, the DNS resolution process obtains the corresponding IP address so that the browser can communicate with the required server.
•	A record: Provides an IPv4 address associated with a domain name.
•	AAAA record: Provides an IPv6 address associated with a domain name.
•	Purpose: Enables users to access websites without needing to remember their numerical IP addresses.
b. Reverse DNS Lookup (IP Address to Hostname)
A reverse DNS lookup works in the opposite direction by searching for a hostname associated with a given IP address. It uses a DNS record called a PTR (Pointer) record to obtain the hostname, if one is configured.
For example, a reverse lookup of 8.8.8.8 may return dns.google when the corresponding reverse DNS record is available.
Reverse DNS lookup is useful for identifying network hosts, analyzing server logs, troubleshooting connectivity issues, and checking email-server configurations. However, a reverse lookup may not return a hostname if no suitable PTR record exists.
Working of DNS Lookup
1.	The user provides a domain name or an IP address for lookup.
2.	The application sends the request to the system's DNS resolution mechanism.
3.	For a forward lookup, DNS retrieves the associated IPv4 or IPv6 address.
4.	For a reverse lookup, the system searches for a PTR record corresponding to the supplied IP address.
5.	The resolved address or hostname is returned and displayed to the user.
Applications of DNS Lookup
•	Resolving website domain names into IP addresses.
•	Finding hostnames associated with IP addresses.
•	Diagnosing DNS resolution and network connectivity problems.
•	Identifying hosts during network monitoring and analysis.
•	Verifying DNS records and server configurations.

3. Code 

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. URL to IP Address");
            System.out.println("2. IP Address to Hostname");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter domain name: ");
                String domain = sc.nextLine();

                InetAddress address =
                        InetAddress.getByName(domain);

                System.out.println("IP Address: "
                        + address.getHostAddress());

            } else if (choice == 2) {
                System.out.print("Enter IP Address: ");
                String ip = sc.nextLine();

                InetAddress address =
                        InetAddress.getByName(ip);

                System.out.println("Hostname: "
                        + address.getCanonicalHostName());

            } else {
                System.out.println("Invalid choice!");
            }

        } catch (UnknownHostException e) {
            System.out.println("Unable to resolve the address.");
        }

        sc.close();
    }
}

4. Output
 


Experiment No. 17

1. Title
Write a program to analyze following packet formats captured through Wireshark for wired Network. 
1.Ethernet   2.IP   3.TCP  4.UDP

2. Theory
Wireshark is a network protocol analyzer used to capture and examine packets transmitted over a network. It helps us understand how devices communicate and how data is structured at different layers of the network.
When data travels through a network, it is divided into packets. Each packet contains control information in its header and may contain actual application data in its payload.
The main packet formats studied in this practical are:

A. Ethernet Frame
Ethernet operates at the Data Link Layer (Layer 2) of the OSI model. It is used to transfer frames between devices on a local network.
An Ethernet frame contains:
•	Destination MAC address: Identifies the receiving network interface.
•	Source MAC address: Identifies the sending network interface.
•	Type/Length: Identifies the upper-layer protocol or payload length.
•	Data: Contains the packet being carried.
•	FCS (Frame Check Sequence): Helps detect transmission errors.

B. IP Packet
The Internet Protocol operates at the Network Layer (Layer 3). It is responsible for logical addressing and forwarding packets between networks.
An IP packet contains:
•	Source IP address: Address of the sending device.
•	Destination IP address: Address of the receiving device.
•	TTL (Time To Live): Limits how long a packet can circulate in a network.
•	Protocol: Identifies the next-layer protocol, such as TCP or UDP.
•	Payload: Contains transport-layer data.

C. TCP Segment
TCP operates at the Transport Layer (Layer 4). It provides reliable, connection-oriented communication.
Important TCP header fields include:
•	Source and destination port numbers.
•	Sequence and acknowledgment numbers.
•	Flags such as SYN, ACK, FIN, and RST.
•	Window size for flow control.
•	Checksum for error detection.

D. UDP Datagram
UDP is also a Transport Layer protocol, but it is connectionless and does not guarantee delivery or packet ordering.
Its header contains:
•	Source port.
•	Destination port.
•	Length.
•	Checksum.
UDP has a smaller header than TCP and is commonly used in DNS queries, streaming, and real-time applications.

3. Code 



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
            cout << "Source MAC      : "
                 << macAddress(packet + 6) << '\n';
            cout << "Destination MAC : "
                 << macAddress(packet) << '\n';

            uint16_t type = read16(packet + 12);
            cout << "Frame Type      : 0x"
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
        cout << "Version         : " << version << '\n';
        cout << "Header Length   : "
             << ipHeaderLength << " bytes\n";
        cout << "Total Length    : " << ipTotalLength << '\n';
        cout << "TTL             : " << int(ip[8]) << '\n';
        cout << "Protocol Number : " << int(protocol) << '\n';
        cout << "Source IP       : " << ipAddress(sourceIP) << '\n';
        cout << "Destination IP  : "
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
            cout << "Source Port      : " << sourcePort << '\n';
            cout << "Destination Port : "
                 << destinationPort << '\n';
            cout << "Sequence Number  : " << sequence << '\n';
            cout << "Acknowledgment   : "
                 << acknowledgment << '\n';

            cout << "Flags            : ";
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
            cout << "Source Port      : " << read16(udp) << '\n';
            cout << "Destination Port : "
                 << read16(udp + 2) << '\n';
            cout << "Length            : " << read16(udp + 4) << '\n';
            cout << "Checksum          : " << read16(udp + 6) << '\n';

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
4. Output

Terminal
   

tcp  
udp 
ip 



Experiment No. 18
Write a program using TCP Berkeley socket primitives for wired /wireless network for  Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 

1. Title
Implement a Multithreaded Chat Application Using TCP Berkeley Sockets.
2. Theory

TCP (Transmission Control Protocol) is a connection-oriented transport layer protocol that provides reliable, ordered, and error-checked data transmission between devices over a network. Berkeley sockets provide an interface for communication between applications using network protocols.
In this experiment, a multithreaded chat application is implemented in Java using TCP sockets. The server listens for client connections on port 54003 and creates a separate thread to handle each connected client. Messages received from one client are broadcast to all other connected clients. The client uses a separate receiver thread to receive messages while the main thread accepts keyboard input and sends messages to the server.
This experiment demonstrates socket programming, multithreading, client-server communication, and message broadcasting. Wireshark can be used to capture and analyze TCP packets, including connection establishment, data transfer, and connection termination.

3. Code
File 1: TCPChatServer.java
import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TCPChatServer {
    private static final int PORT = 54003;

    private static final Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(message);
            }
        }
    }

    static class ClientHandler implements Runnable {
        private final Socket socket;
        private PrintWriter out;
        private String name;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }

        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))
            ) {
                out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Enter your name:");
                name = in.readLine();

                if (name == null || name.trim().isEmpty()) {
                    name = "Guest";
                }

                System.out.println(name + " connected.");
                broadcast(name + " joined the chat.", this);

                String message;
                while ((message = in.readLine()) != null) {
                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }

                    System.out.println(name + ": " + message);
                    broadcast(name + ": " + message, this);
                }
            } catch (IOException e) {
                System.out.println("Connection error: " + e.getMessage());
            } finally {
                clients.remove(this);

                if (name != null) {
                    broadcast(name + " left the chat.", this);
                }

                try {
                    socket.close();
                } catch (IOException ignored) {
                }

                System.out.println("Client disconnected.");
            }
        }
    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println(
                "Multithreaded TCP chat server listening on port " + PORT
            );

            while (true) {
                Socket socket = serverSocket.accept();

                ClientHandler handler = new ClientHandler(socket);
                clients.add(handler);

                System.out.println(
                    "Client connected. Active clients: " + clients.size()
                );

                new Thread(handler).start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
File 2: TCPChatClient.java
import java.io.*;
import java.net.*;

public class TCPChatClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 54003;

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER_IP, PORT);
            BufferedReader serverInput = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOutput = new PrintWriter(
                socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))
        ) {
            System.out.println("Connected to the chat server.");

            Thread receiver = new Thread(() -> {
                try {
                    String message;

                    while ((message = serverInput.readLine()) != null) {
                        System.out.println("\n" + message);
                        System.out.print("> ");
                    }
                } catch (IOException e) {
                    // Connection closed.
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            String message;

            while ((message = keyboard.readLine()) != null) {
                serverOutput.println(message);

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Connection failed. Start the server first. "
                + e.getMessage()
            );
        }
    }
}

4. Output
 

Experiment No. 19
Write a program using UDP Berkeley socket primitives for wired /wireless network for  Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.

1. Title

Implement a Multithreaded Chat Application Using UDP Berkeley Sockets.

2. Theory
UDP (User Datagram Protocol) is a connectionless transport layer protocol that allows applications to exchange datagrams without establishing a connection before transmission. Unlike TCP, UDP does not guarantee message delivery, ordering, or retransmission of lost packets.
In this experiment, a multithreaded chat application is implemented in Java using UDP sockets. The relay server listens for incoming datagrams on port 54005 and dynamically registers client endpoints. When a client sends a message, the server forwards it to all other registered clients. The client uses a separate receiver thread to receive incoming messages while the main thread accepts keyboard input and sends datagrams to the server.
A socket timeout allows the receiver thread to periodically check whether it should continue running. This experiment demonstrates connectionless communication, UDP socket programming, multithreading, and message relaying. Wireshark can be used to capture UDP datagrams using the display filter udp.port == 54005.

3. Code
File 1: UDPChatServer.java
import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class UDPChatServer {
    private static final int PORT = 54005;

    private static final Set<SocketAddress> peers =
            ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        try (DatagramSocket server = new DatagramSocket(PORT)) {
            System.out.println(
                "UDP chat relay listening on port " + PORT + "..."
            );

            byte[] buffer = new byte[1200];

            while (true) {
                DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length);

                server.receive(packet);

                SocketAddress sender = packet.getSocketAddress();

                if (peers.add(sender)) {
                    System.out.println(
                        "New peer registered. Total peers: " + peers.size()
                    );
                }

                String message = new String(
                    packet.getData(),
                    packet.getOffset(),
                    packet.getLength(),
                    StandardCharsets.UTF_8
                );

                String relay = packet.getAddress().getHostAddress()
                        + ": " + message;

                System.out.println(relay);

                byte[] data = relay.getBytes(StandardCharsets.UTF_8);

                for (SocketAddress peer : peers) {
                    if (!peer.equals(sender)) {
                        try {
                            DatagramPacket outgoing =
                                new DatagramPacket(
                                    data, data.length, peer
                                );
                            server.send(outgoing);
                        } catch (IOException e) {
                            System.out.println(
                                "Could not send to peer: " + peer
                            );
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
File 2: UDPChatClient.java
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

public class UDPChatClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 54005;

    public static void main(String[] args) {
        try (
            DatagramSocket socket = new DatagramSocket();
            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in))
        ) {
            socket.setSoTimeout(500);

            InetAddress serverAddress =
                    InetAddress.getByName(SERVER_IP);

            AtomicBoolean running = new AtomicBoolean(true);

            Thread receiver = new Thread(() -> {
                byte[] buffer = new byte[1200];

                while (running.get()) {
                    try {
                        DatagramPacket packet =
                            new DatagramPacket(buffer, buffer.length);

                        socket.receive(packet);

                        String message = new String(
                            packet.getData(),
                            packet.getOffset(),
                            packet.getLength(),
                            StandardCharsets.UTF_8
                        );

                        System.out.println(
                            "\n[peer] " + message + "\n> "
                        );
                    } catch (SocketTimeoutException e) {
                        // Check running status and continue.
                    } catch (IOException e) {
                        if (running.get()) {
                            System.out.println(
                                "Receive error: " + e.getMessage()
                            );
                        }
                        break;
                    }
                }
            });

            receiver.start();

            System.out.println(
                "Connected to UDP relay. Type messages; "
                + "use /quit to exit."
            );
            System.out.print("> ");

            String line;

            while ((line = keyboard.readLine()) != null) {
                if (line.equals("/quit")) {
                    break;
                }

                byte[] data = line.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(
                    data,
                    data.length,
                    serverAddress,
                    PORT
                );

                socket.send(packet);
                System.out.print("> ");
            }

            running.set(false);
            socket.close();
            receiver.join();

        } catch (IOException | InterruptedException e) {
            System.out.println("Client error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

4. Output

 
_________________________________________________________

