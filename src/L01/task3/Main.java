package L01.task3;

import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        int n = 10;
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = (int) (Math.random() * 21) - 10;
            }
        }

        System.out.println("Згенерована матриця 10x10:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", a[i][j]);
            }
            System.out.println();
        }

        int count = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i][j] > 0) {
                    count++;
                }
            }
        }

        System.out.println("\nКількість додатних елементів вище головної діагоналі: " + count);

        BigInteger factorial = BigInteger.ONE;
        for (int i = 1; i <= count; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        System.out.println("Факторіал (" + count + "!): " + factorial);
    }
}