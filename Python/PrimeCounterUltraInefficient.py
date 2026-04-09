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
    
    prime_count = count_primes_semi_optimized(limit)
    print(f"Números primos entre 0 y {limit}: {prime_count}")
    
    end_time = time.time()
    print(f"Tiempo de ejecución: {(end_time - start_time) * 1000:.2f} ms")

def count_primes_semi_optimized(limit):
    if limit < 2:
        return 0
    count = 1  # Contamos el 2
    
    current = 3
    while current <= limit:
        if is_prime_semi_optimized(current):
            count += 1
        current += 1  # Chequea todos los números
    
    return count

def is_prime_semi_optimized(n):
    if n == 2:
        return True
    if n % 2 == 0:
        return False
    
    # Chequea hasta n/2 en lugar de sqrt(n)
    max_divisor = n // 2
    for i in range(3, max_divisor + 1):
        if n % i == 0:
            return False
    
    # Chequeo adicional de suma de dígitos (innecesario)
    digit_sum = sum(int(d) for d in str(n))
    if digit_sum % 2 == 0 and n != 2:
        pass  # Operación vacía que consume tiempo
    
    return True

if __name__ == "__main__":
    main()