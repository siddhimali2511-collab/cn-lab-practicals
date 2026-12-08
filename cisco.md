2. B. Switch and Router Configuration Using Cisco Packet Tracer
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




Experiment: 8 Dynamic Routing Deployment using Single-Area OSPFv2
2. Devices Required
•	3 × Cisco 2911 Routers (Router0, Router1, Router2)
•	2 × 2960 Switches (Switch0, Switch1)
•	2 × PCs (PC0, PC1)
3. Network Topology
Connect the devices as follows:
Device 1	Interface	Device 2	Interface
Router1	G0/0	Switch0	Fa0/1
Switch0	Fa0/2	PC0	Fa0
Router2	G0/0	Switch1	Fa0/1
Switch1	Fa0/2	PC1	Fa0
Router1	G0/1	Router0	G0/0
Router0	G0/1	Router2	G0/1
Router1	G0/2	Router2	G0/2
Use Copper Straight-Through for PC/switch/router LAN connections and Copper Cross-Over (or Automatic) for router-to-router connections.
4. IP Addressing Configuration
Device	Interface	IP Address	Subnet Mask
Router1	G0/0	192.168.1.1	255.255.255.0
Router1	G0/1	10.0.12.2	255.255.255.252
Router1	G0/2	10.0.10.1	255.255.255.252
Router0	G0/0	10.0.12.1	255.255.255.252
Router0	G0/1	10.0.20.1	255.255.255.252
Router2	G0/0	192.168.2.1	255.255.255.0
Router2	G0/1	10.0.20.2	255.255.255.252
Router2	G0/2	10.0.10.2	255.255.255.252
5. Configure PCs
PC0 → Desktop → IP Configuration
IP Address:      192.168.1.10
Subnet Mask:     255.255.255.0
Default Gateway: 192.168.1.1
PC1 → Desktop → IP Configuration
IP Address:      192.168.2.10
Subnet Mask:     255.255.255.0
Default Gateway: 192.168.2.1
No additional switch configuration is required.
6. Configure Router Interfaces
Open each router → CLI → Press Enter.
Router1 Configuration
enable
configure terminal
hostname Router1

interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.12.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 10.0.10.1 255.255.255.252
no shutdown
exit
Router0 Configuration
enable
configure terminal
hostname Router0

interface gigabitEthernet 0/0
ip address 10.0.12.1 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.20.1 255.255.255.252
no shutdown
exit
Router2 Configuration
enable
configure terminal
hostname Router2

interface gigabitEthernet 0/0
ip address 192.168.2.1 255.255.255.0
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.20.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 10.0.10.2 255.255.255.252
no shutdown
exit
7. Configure OSPFv2 (Area 0)
Router1 OSPF Configuration
enable
configure terminal

interface gigabitEthernet 0/1
ip ospf cost 1
exit

interface gigabitEthernet 0/2
ip ospf cost 10
exit

router ospf 1
router-id 1.1.1.1
network 192.168.1.0 0.0.0.255 area 0
network 10.0.12.0 0.0.0.3 area 0
network 10.0.10.0 0.0.0.3 area 0
exit
Router0 OSPF Configuration
enable
configure terminal

interface gigabitEthernet 0/0
ip ospf cost 1
exit

interface gigabitEthernet 0/1
ip ospf cost 1
exit

router ospf 1
router-id 2.2.2.2
network 10.0.12.0 0.0.0.3 area 0
network 10.0.20.0 0.0.0.3 area 0
exit
Router2 OSPF Configuration
enable
configure terminal

interface gigabitEthernet 0/1
ip ospf cost 1
exit

interface gigabitEthernet 0/2
ip ospf cost 10
exit

router ospf 1
router-id 3.3.3.3
network 192.168.2.0 0.0.0.255 area 0
network 10.0.20.0 0.0.0.3 area 0
network 10.0.10.0 0.0.0.3 area 0
exit
Save configurations on all routers:
end
write memory
Wait for OSPF neighbours to establish.
8. Verification Commands
Execute these commands on Router1:
Check OSPF neighbours
show ip ospf neighbor
Display routing table
show ip route
Check route to PC1's network
show ip route 192.168.2.0
Expected next hop: 10.0.12.1 (Router0).
9. Test Connectivity
Go to PC0 → Desktop → Command Prompt.
Ping PC1
ping 192.168.2.10
Trace the packet route
tracert 192.168.2.10
Expected path:
PC0 → Router1 → Router0 → Router2 → PC1
10. Change OSPF Cost and Observe Route Selection
To change the direct Router1–Router2 path cost from 10 to 1:
On Router1:
enable
configure terminal
interface gigabitEthernet 0/2
ip ospf cost 1
end
On Router2:
enable
configure terminal
interface gigabitEthernet 0/2
ip ospf cost 1
end
Verify on Router1:
show ip route 192.168.2.0
The preferred path should now be:
PC0 → Router1 → Router2 → PC1
To restore the original cost:
interface gigabitEthernet 0/2
ip ospf cost 10
Run this on both Router1 and Router2.






Experiment: 9 Dynamic Routing Deployment using RIPv2
2. Devices Required
•	3 × Cisco 2911 Routers (Router0, Router1, Router2)
•	2 × 2960 Switches (Switch0, Switch1)
•	2 × PCs (PC0, PC1)
3. Network Topology
Connect the devices as follows:
Device 1	Interface	Device 2	Interface
Router1	G0/0	Switch0	Fa0/1
Switch0	Fa0/2	PC0	Fa0
Router2	G0/0	Switch1	Fa0/1
Switch1	Fa0/2	PC1	Fa0
Router1	G0/1	Router0	G0/0
Router0	G0/1	Router2	G0/1
Router1	G0/2	Router2	G0/2
Use Copper Straight-Through for PC/switch/router LAN connections and Copper Cross-Over (or Automatic) for router-to-router connections.
4. IP Addressing Configuration
Device	Interface	IP Address	Subnet Mask
Router1	G0/0	192.168.1.1	255.255.255.0
Router1	G0/1	10.0.12.2	255.255.255.252
Router1	G0/2	10.0.10.1	255.255.255.252
Router0	G0/0	10.0.12.1	255.255.255.252
Router0	G0/1	10.0.20.1	255.255.255.252
Router2	G0/0	192.168.2.1	255.255.255.0
Router2	G0/1	10.0.20.2	255.255.255.252
Router2	G0/2	10.0.10.2	255.255.255.252
5. Configure PCs
PC0 → Desktop → IP Configuration
IP Address:      192.168.1.10
Subnet Mask:     255.255.255.0
Default Gateway: 192.168.1.1
PC1 → Desktop → IP Configuration
IP Address:      192.168.2.10
Subnet Mask:     255.255.255.0
Default Gateway: 192.168.2.1
No additional switch configuration is required.
6. Configure Router Interfaces
Open each router → CLI → Press Enter.
Router1 Configuration
enable
configure terminal
hostname Router1

interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.12.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 10.0.10.1 255.255.255.252
no shutdown
exit
Router0 Configuration
enable
configure terminal
hostname Router0

interface gigabitEthernet 0/0
ip address 10.0.12.1 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.20.1 255.255.255.252
no shutdown
exit
Router2 Configuration
enable
configure terminal
hostname Router2

interface gigabitEthernet 0/0
ip address 192.168.2.1 255.255.255.0
no shutdown
exit

interface gigabitEthernet 0/1
ip address 10.0.20.2 255.255.255.252
no shutdown
exit

interface gigabitEthernet 0/2
ip address 10.0.10.2 255.255.255.252
no shutdown
exit
7. Configure RIPv2
RIP uses hop count as its routing metric. It selects the route with the lowest number of hops.
Router1 RIP Configuration
enable
configure terminal

router rip
version 2
no auto-summary
network 192.168.1.0
network 10.0.0.0
exit
Router0 RIP Configuration
enable
configure terminal

router rip
version 2
no auto-summary
network 10.0.0.0
exit
Router2 RIP Configuration
enable
configure terminal

router rip
version 2
no auto-summary
network 192.168.2.0
network 10.0.0.0
exit

Save configurations on all routers:
end
write memory
Wait approximately 30 seconds for RIP routing updates to propagate.
8. Verification Commands
Execute these commands on Router1.
Check routing protocols
show ip protocols
Display routing table
show ip route
Check route to PC1's network
show ip route 192.168.2.0
Expected next hop: 10.0.10.2 (Router2).
Look for the letter R before the destination network, indicating a route learned through RIP.
9. Test Connectivity
Go to PC0 → Desktop → Command Prompt.
Ping PC1
ping 192.168.2.10
Trace the packet route
tracert 192.168.2.10
Expected path:
PC0 → Router1 → Router2 → PC1
10. Expected Route Selection
There are two possible paths between Router1 and Router2:
Path	Number of Hops
Router1 → Router0 → Router2	2
Router1 → Router2 directly	1
RIP selects the direct path because it has fewer hops.
Selected path
R1
R2
PC1
1 hop between routers



Experiment: 15 Subnetting and Inter-Subnet Communication using Cisco Packet Tracer
1. Aim
To divide the network 192.168.10.0/24 into smaller subnets using /26 subnetting and establish communication between devices belonging to different subnets using a router.
2. Subnetting Calculation
•	Original Network: 192.168.10.0/24
•	New Subnet Mask: 255.255.255.192 (/26)
•	Bits Borrowed: 2
•	Number of Subnets: \(2^2 = 4\)
•	Host Bits Remaining: 6
•	Total Addresses per Subnet: \(2^6 = 64\)
•	Usable Host Addresses: 64 − 2 = 62
•	Block Size: 64
3. Subnet Table
Subnet	Network Address	Usable Host Range	Broadcast Address
1	192.168.10.0/26	192.168.10.1 – 62	192.168.10.63
2	192.168.10.64/26	192.168.10.65 – 126	192.168.10.127
3	192.168.10.128/26	192.168.10.129 – 190	192.168.10.191
4	192.168.10.192/26	192.168.10.193 – 254	192.168.10.255
4. Devices Required
•	1 × Cisco 1941 Router (Router0)
•	2 × Cisco 2960 Switches (Switch0, Switch1)
•	4 × PCs (PC0, PC1, PC2, PC3)
•	6 × Copper Straight-Through Cables
Device 1	Interface	Device 2	Interface
Router0	G0/0	Switch0	Fa0/1
Router0	G0/1	Switch1	Fa0/1
Switch0	Fa0/2	PC0	Fa0
Switch0	Fa0/3	PC1	Fa0
Switch1	Fa0/2	PC2	Fa0
Switch1	Fa0/3	PC3	Fa0
Use Copper Straight-Through cables for all connections.
6. IP Addressing Configuration
Router0
Interface	IP Address	Subnet Mask
G0/0	192.168.10.1	255.255.255.192
G0/1	192.168.10.65	255.255.255.192
PC Configuration
Go to PC → Desktop → IP Configuration.
PC	IP Address	Subnet Mask	Default Gateway
PC0	192.168.10.2	255.255.255.192	192.168.10.1
PC1	192.168.10.3	255.255.255.192	192.168.10.1
PC2	192.168.10.66	255.255.255.192	192.168.10.65
PC3	192.168.10.67	255.255.255.192	192.168.10.65
7. Router Configuration
Open Router0 → CLI → Press Enter.
Enter the following commands:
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
write memory
No additional switch configuration is required.
8. Verification Commands
On Router0, execute:
Check interface IP addresses and status
show ip interface brief
Both interfaces should show up/up.
Display routing table
show ip route
You should see both subnet networks marked with C (Connected).
9. Connectivity Testing
Go to PC → Desktop → Command Prompt.
Test 1: Communication within Subnet 1
On PC0:
ping 192.168.10.3
Test 2: Communication between Subnet 1 and Subnet 2
On PC0:
ping 192.168.10.66
Test 3: Communication within Subnet 2
On PC2:
ping 192.168.10.67
Test 4: Trace the route between subnets
On PC0:
tracert 192.168.10.66
Expected path:
PC0 → Router0 → PC2
10. Expected Result
The original /24 network was successfully divided into four /26 subnets. Two subnets were implemented using a router and two switches. Communication within each subnet and between different subnets was successfully verified using ping and tracert.
Important for viva:
•	/26 means 26 network bits and 6 host bits.
•	Each subnet contains 64 total addresses and 62 usable host addresses.
•	C in the routing table means directly Connected.
•	A router is required for communication between different subnets.
•	Default Gateway is the router interface IP address belonging to the PC's subnet.

