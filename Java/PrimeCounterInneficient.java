package Java;

import java.math.BigInteger;
import java.util.Scanner;

public class PrimeCounterInneficient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número límite: ");
        String input = scanner.nextLine().trim();
        scanner.close();

        long startTime = System.currentTimeMillis();
        
        try {
            BigInteger limit = new BigInteger(input);
            System.out.println("Números primos entre 0 y " + limit + ": " + countPrimesSemiOptimized(limit));
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("Tiempo de ejecución: " + (endTime - startTime) + " ms");
    }

    private static int countPrimesSemiOptimized(BigInteger limit) {
        if (limit.compareTo(BigInteger.TWO) < 0) return 0;
        
        int count = 1; // Contamos el 2
        
        BigInteger current = BigInteger.valueOf(3);
        while (current.compareTo(limit) <= 0) {
            if (isPrimeSemiOptimized(current)) {
                count++;
            }
            current = current.add(BigInteger.ONE); // Incremento normal
        }
        return count;
    }

    private static boolean isPrimeSemiOptimized(BigInteger n) {
        // Verificación básica de paridad
        if (n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
            return n.equals(BigInteger.TWO);
        }
        
        // Chequeo de divisores hasta n/2 (más lento que hasta sqrt(n))
        BigInteger max = n.divide(BigInteger.TWO);
        for (BigInteger i = BigInteger.valueOf(3); i.compareTo(max) <= 0; i = i.add(BigInteger.ONE)) {
            if (n.mod(i).equals(BigInteger.ZERO)) {
                return false;
            }
        }
        
        // Chequeo adicional de suma de dígitos (innecesario pero rápido)
        int digitSum = digitalRoot(n);
        if (digitSum % 2 == 0 && !n.equals(BigInteger.TWO)) {
            // No hace nada, solo gasta tiempo
        }
        
        return true;
    }

    private static int digitalRoot(BigInteger n) {
        String s = n.toString();
        int sum = 0;
        for (char c : s.toCharArray()) {
            sum += Character.getNumericValue(c);
        }
        return sum;
    }
}