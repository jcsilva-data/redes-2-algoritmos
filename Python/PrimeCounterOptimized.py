import time
import math

def main():
    input_limit = input("Ingrese el número límite: ").strip()
    start_time = time.time()
    
    try:
        limit = int(input_limit)
        if limit < 0:
            raise ValueError
    except ValueError:
        print("Entrada inválida.")
        return
    
    prime_count = count_primes_up_to(limit)
    print(f"Números primos entre 0 y {limit}: {prime_count}")
    
    end_time = time.time()
    print(f"Tiempo de ejecución: {(end_time - start_time) * 1000:.2f} ms")

def count_primes_up_to(limit):
    if limit < 2:
        return 0
    # Usar criba si el límite es menor o igual a Long.MAX_VALUE (2^63 -1)
    if limit <= (1 << 63) - 1:
        return sieve_of_eratosthenes(limit)
    else:
        return big_number_prime_count(limit)

def sieve_of_eratosthenes(limit):
    if limit < 2:
        return 0
    
    # Usar bytearray para optimizar memoria
    is_prime = bytearray([1]) * (limit + 1)
    is_prime[0] = 0
    is_prime[1] = 0
    
    for i in range(2, int(math.isqrt(limit)) + 1):
        if is_prime[i]:
            is_prime[i*i : limit+1 : i] = b'\x00' * len(is_prime[i*i : limit+1 : i])
    
    return sum(is_prime)

def big_number_prime_count(limit):
    if limit < 2:
        return 0
    count = 1  # Contamos el 2
    candidate = 3
    while candidate <= limit:
        if is_prime_optimized(candidate):
            count += 1
        candidate += 2
    return count

def is_prime_optimized(n):
    if n == 2:
        return True
    if n % 2 == 0:
        return False
    
    sqrt_n = math.isqrt(n)
    for i in range(3, sqrt_n + 1, 2):
        if n % i == 0:
            return False
    return True

if __name__ == "__main__":
    main()