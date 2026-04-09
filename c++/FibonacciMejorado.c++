#include <iostream>
#include <string>
#include <vector>
#include <chrono>
#include <memory>
#include <gmpxx.h>

using namespace std;
using namespace chrono;

// Prototipos para manejo explícito de memoria
vector<bool> *createSieve(uint64_t limit)
{
    return new vector<bool>(limit + 1, true);
}

void destroySieve(vector<bool> *sieve)
{
    delete sieve;
}

int sieveOfEratosthenes(uint64_t limit)
{
    if (limit < 2)
        return 0;

    unique_ptr<vector<bool>> sieve(createSieve(limit));
    (*sieve)[0] = (*sieve)[1] = false;

    for (uint64_t i = 2; i * i <= limit; ++i)
    {
        if ((*sieve)[i])
        {
            for (uint64_t j = i * i; j <= limit; j += i)
            {
                (*sieve)[j] = false;
            }
        }
    }

    int count = 0;
    for (bool prime : *sieve)
    {
        if (prime)
            count++;
    }

    // Liberación explícita con swap
    vector<bool>().swap(*sieve);
    destroySieve(sieve.release());

    return count;
}

bool isPrimeOptimized(mpz_class n)
{
    if (n == 2)
        return true;
    if (n % 2 == 0)
        return false;

    mpz_class sqrt_n;
    mpz_sqrt(sqrt_n.get_mpz_t(), n.get_mpz_t());

    for (mpz_class i = 3; i <= sqrt_n; i += 2)
    {
        if (n % i == 0)
            return false;
    }
    return true;
}

int bigNumberPrimeCount(const mpz_class &limit)
{
    if (limit < 2)
        return 0;

    int count = 1;
    mpz_class candidate = 3;
    mpz_class step = 2;

    while (candidate <= limit)
    {
        if (isPrimeOptimized(candidate))
            count++;
        mpz_add(candidate.get_mpz_t(), candidate.get_mpz_t(), step.get_mpz_t());
    }

    // Limpieza explícita de GMP
    candidate.clear();
    step.clear();
    return count;
}

int countPrimesUpTo(const mpz_class &bigLimit)
{
    if (bigLimit < 2)
        return 0;

    if (mpz_fits_ulong_p(bigLimit.get_mpz_t()))
    {
        return sieveOfEratosthenes(bigLimit.get_ui());
    }
    else
    {
        return bigNumberPrimeCount(bigLimit);
    }
}

int main()
{
    string input;
    cout << "Ingrese el número límite: ";
    getline(cin, input);

    auto start = high_resolution_clock::now();

    try
    {
        mpz_class limit;
        limit.set_str(input, 10);
        int count = countPrimesUpTo(limit);
        cout << "Números primos entre 0 y " << input << ": " << count << endl;

        // Limpieza explícita
        limit.clear();
    }
    catch (...)
    {
        cerr << "Entrada inválida" << endl;
    }

    auto stop = high_resolution_clock::now();
    auto duration = duration_cast<milliseconds>(stop - start);

    cout << "Tiempo de ejecución: " << duration.count() << " ms" << endl;

    return 0;
}