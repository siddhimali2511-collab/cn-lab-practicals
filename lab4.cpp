//crc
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
