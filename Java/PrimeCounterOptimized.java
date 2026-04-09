package Java;
import java.math.BigInteger;
import java.util.Scanner;

public class PrimeCounterOptimized {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número límite: ");
        String input = scanner.nextLine().trim();
        scanner.close();

        long startTime = System.currentTimeMillis();
        
        try {
            BigInteger limit = new BigInteger(input);
            int primeCount = countPrimesUpTo(limit);
            System.out.println("Números primos entre 0 y " + limit + ": " + primeCount);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("Tiempo de ejecución: " + (endTime - startTime) + " ms");
    }

    private static int countPrimesUpTo(BigInteger bigLimit) {
        if (bigLimit.compareTo(BigInteger.TWO) < 0) return 0;
        
        // Convertir a long si es posible para usar criba eficiente
        if (bigLimit.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
            long limit = bigLimit.longValueExact();
            return sieveOfEratosthenes(limit);
        } else {
            return bigNumberPrimeCount(bigLimit);
        }
    }

    // Algoritmo eficiente para números hasta Long.MAX_VALUE
    private static int sieveOfEratosthenes(long limit) {
        if (limit < 2) return 0;
        
        boolean[] isPrime = new boolean[(int)(limit + 1)];
        java.util.Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        
        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        
        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) count++;
        }
        return count;
    }

    // Algoritmo optimizado para números muy grandes (BigInteger)
    private static int bigNumberPrimeCount(BigInteger limit) {
        if (limit.compareTo(BigInteger.TWO) < 0) return 0;
        
        int count = 1; // Contando el 2
        
        BigInteger candidate = BigInteger.valueOf(3);
        while (candidate.compareTo(limit) <= 0) {
            if (isPrimeOptimized(candidate)) {
                count++;
            }
            candidate = candidate.add(BigInteger.TWO);
        }
        
        return count;
    }

    private static boolean isPrimeOptimized(BigInteger n) {
        if (n.equals(BigInteger.TWO)) return true;
        if (n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) return false;
        
        BigInteger sqrt = n.sqrt();
        for (BigInteger i = BigInteger.valueOf(3); i.compareTo(sqrt) <= 0; i = i.add(BigInteger.TWO)) {
            if (n.mod(i).equals(BigInteger.ZERO)) {
                return false;
            }
        }
        return true;
    }
}