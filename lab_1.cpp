//line encoding
#include <iostream>
#include <string>
#include <vector>
#include <algorithm>
using namespace std;

const int BITS_PER_LINE = 16; 

bool validBits(string bits)
{
    if (bits.length() == 0)
        return false;

    for (char bit : bits)
    {
        if (bit != '0' && bit != '1')
            return false;
    }
    return true;
}

// prints the row of 0s and 1s under the graph
void printBits(string bits, int start, int end)
{
    cout << "     ";
    for (int i = start; i < end; i++)
    {
        cout << "  " << bits[i] << " ";
    }
    cout << endl;
}

void unipolarNRZ(string bits)
{
    cout << "\n Unipolar NRZ :" << endl;

    for (int start = 0; start < bits.length(); start += BITS_PER_LINE)
    {
        int end = min((int)bits.length(), start + BITS_PER_LINE);

        cout << "\n +V  ";
        for (int i = start; i < end; i++)
        {
            if (bits[i] == '1')
                cout << "----";
            else
                cout << "    ";
        }

        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            if (i > 0 && bits[i] != bits[i - 1])
                cout << "|   ";
            else
                cout << "    ";
        }

        cout << "\n 0V  ";
        for (int i = start; i < end; i++)
        {
            if (bits[i] == '0')
                cout << "----";
            else
                cout << "    ";
        }

        cout << endl;
        printBits(bits, start, end);
    }
}

void polarNRZL(string bits)
{
    cout << "\n Polar NRZ-L :" << endl;

    for (int start = 0; start < bits.length(); start += BITS_PER_LINE)
    {
        int end = min((int)bits.length(), start + BITS_PER_LINE);

        cout << "\n +V  ";
        for (int i = start; i < end; i++)
        {
            if (bits[i] == '0')
                cout << "----";
            else
                cout << "    ";
        }

        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            if (i > 0 && bits[i] != bits[i - 1])
                cout << "|   ";
            else
                cout << "    ";
        }

        cout << "\n -V  ";
        for (int i = start; i < end; i++)
        {
            if (bits[i] == '1')
                cout << "----";
            else
                cout << "    ";
        }

        cout << endl;
        printBits(bits, start, end);
    }
}

void polarNRZI(string bits)
{
    // work out the level of every bit first (same as your code)
    vector<int> levels;
    int currentLevel = 1;

    for (char bit : bits)
    {
        if (bit == '1')
            currentLevel = -currentLevel;
        levels.push_back(currentLevel);
    }

    cout << "\n Polar NRZ-I :" << endl;

    for (int start = 0; start < bits.length(); start += BITS_PER_LINE)
    {
        int end = min((int)bits.length(), start + BITS_PER_LINE);

        cout << "\n +V  ";
        for (int i = start; i < end; i++)
        {
            if (levels[i] == 1)
                cout << "----";
            else
                cout << "    ";
        }

        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            if (i > 0 && levels[i] != levels[i - 1])
                cout << "|   ";
            else
                cout << "    ";
        }

        cout << "\n -V  ";
        for (int i = start; i < end; i++)
        {
            if (levels[i] == -1)
                cout << "----";
            else
                cout << "    ";
        }

        cout << endl;
        printBits(bits, start, end);
    }
}

void bipolar(string bits)
{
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

    cout << "\n Bipolar :" << endl;

    for (int start = 0; start < bits.length(); start += BITS_PER_LINE)
    {
        int end = min((int)bits.length(), start + BITS_PER_LINE);

        cout << "\n +V  ";
        for (int i = start; i < end; i++)
        {
            if (levels[i] == 1)
                cout << "----";
            else
                cout << "    ";
        }

        // line between +V and 0V
        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            if (i > 0 && levels[i] != levels[i - 1] && (levels[i] == 1 || levels[i - 1] == 1))
                cout << "|   ";
            else
                cout << "    ";
        }

        cout << "\n 0V  ";
        for (int i = start; i < end; i++)
        {
            if (levels[i] == 0)
                cout << "----";
            else
                cout << "    ";
        }

        // line between 0V and -V
        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            if (i > 0 && levels[i] != levels[i - 1] && (levels[i] == -1 || levels[i - 1] == -1))
                cout << "|   ";
            else
                cout << "    ";
        }

        cout << "\n -V  ";
        for (int i = start; i < end; i++)
        {
            if (levels[i] == -1)
                cout << "----";
            else
                cout << "    ";
        }

        cout << endl;
        printBits(bits, start, end);
    }
}

// Manchester and Differential Manchester both have two halves per bit,
// so they share this drawing function.
void drawTwoHalves(string bits, vector<int> first, vector<int> second)
{
    for (int start = 0; start < bits.length(); start += BITS_PER_LINE)
    {
        int end = min((int)bits.length(), start + BITS_PER_LINE);

        cout << "\n +V  ";
        for (int i = start; i < end; i++)
        {
            if (first[i] == 1)
                cout << "--";
            else
                cout << "  ";

            if (second[i] == 1)
                cout << "--";
            else
                cout << "  ";
        }

        cout << "\n     ";
        for (int i = start; i < end; i++)
        {
            // | at the start of the bit if the level changes from the previous bit
            if (i > 0 && first[i] != second[i - 1])
                cout << "|";
            else
                cout << " ";

            // | in the middle of the bit (always)
            cout << " | ";
        }

        cout << "\n -V  ";
        for (int i = start; i < end; i++)
        {
            if (first[i] == -1)
                cout << "--";
            else
                cout << "  ";

            if (second[i] == -1)
                cout << "--";
            else
                cout << "  ";
        }

        cout << endl;
        printBits(bits, start, end);
    }
}

void manchester(string bits)
{
    vector<int> first, second;

    for (char bit : bits)
    {
        if (bit == '0')
        {
            first.push_back(1);
            second.push_back(-1);
        }
        else
        {
            first.push_back(-1);
            second.push_back(1);
        }
    }

    cout << "\n Manchester Encoding :" << endl;
    drawTwoHalves(bits, first, second);
}

void differentialManchester(string bits)
{
    vector<int> first, second;
    int current = 1;

    for (char bit : bits)
    {
        if (bit == '0')
            current = -current;

        first.push_back(current);
        current = -current;
        second.push_back(current);
    }

    cout << "\n Differential Manchester :" << endl;
    drawTwoHalves(bits, first, second);
}

int main()
{
    string bits;
    int ch;

    cout << "\n Line Encoding Menu \n 1.Unipolar NRZ \n 2.Polar NRZ-L \n 3.Polar NRZ-I \n 4.Bipolar  \n 5.Manchester \n 6.Differential Manchester";
    cout << "\n Enter choice: ";
    cin >> ch;

    cout << "\n Enter string: ";
    cin >> bits;

    if (!validBits(bits))
    {
        cout << "\n Invalid input. Please enter only 0 or 1.\n";
        return 1;
    }

    switch (ch)
    {
    case 1:
        unipolarNRZ(bits);
        break;

    case 2:
        polarNRZL(bits);
        break;

    case 3:
        polarNRZI(bits);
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
        cout << "\n Invalid Choice!";
    }

    cout << endl;
    return 0;
}