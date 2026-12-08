//hamming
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
