import java.util.Scanner;
import java.math.BigInteger;

public class MathMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMath Menu App:");
            System.out.println("1) Fibonacci");
            System.out.println("2) Factorial");
            System.out.println("3) Multiplication table");
            System.out.println("4) Exit");
            System.out.print("Choose an option: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter 1, 2, 3 or 4.");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    int n = readNonNegativeInt(sc, "Enter n for Fibonacci (n >= 0): ");
                    if (n >= 0) {
                        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));
                    }
                }
                case 2 -> {
                    int n = readNonNegativeInt(sc, "Enter n for Factorial (n >= 0): ");
                    if (n >= 0) {
                        System.out.println(n + "! = " + factorial(n));
                    }
                }
                case 3 -> {
                    int x = readNonNegativeInt(sc, "Enter number for multiplication table (>= 0): ");
                    if (x >= 0) {
                        int m = readNonNegativeInt(sc, "Enter max multiplier (>= 1): ");
                        if (m >= 1) {
                            System.out.println("Multiplication table for " + x + ":");
                            for (int i = 1; i <= m; i++) {
                                System.out.println(x + " x " + i + " = " + (x * i));
                            }
                        } else if (m == -1) {
                            // input error already reported by readNonNegativeInt
                        } else {
                            System.out.println("Max multiplier must be at least 1.");
                        }
                    }
                }
                case 4 -> {
                    System.out.println("Exiting. Goodbye.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Enter 1, 2, 3 or 4.");
            }
        }
    }

    private static int readNonNegativeInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextInt()) {
            System.out.println("Invalid number.");
            sc.next();
            return -1;
        }
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
            return -1;
        }
        return n;
    }

    private static BigInteger fibonacci(int n) {
        if (n == 0) return BigInteger.ZERO;
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;
        for (int i = 1; i < n; i++) {
            BigInteger c = a.add(b);
            a = b;
            b = c;
        }
        return b;
    }

    private static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}