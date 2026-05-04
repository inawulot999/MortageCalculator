package com.inawulot.mortgagecalculator;

import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    private static final byte MONTHS_IN_YEAR = 12;
    private static final byte PERCENT = 100;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int principal = readPositiveInt(scanner, "Principal: ");
            double annualInterest = readNonNegativeDouble(scanner, "Annual Interest Rate: ");
            int years = readPositiveInt(scanner, "Period (Years): ");

            double monthlyInterest = annualInterest / PERCENT / MONTHS_IN_YEAR;
            int numberOfPayments = years * MONTHS_IN_YEAR;
            double mortgage = calculateMortgage(principal, monthlyInterest, numberOfPayments);
            String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);

            System.out.println("Mortgage: " + mortgageFormatted);
        }
    }

    private static double calculateMortgage(int principal, double monthlyInterest, int numberOfPayments) {
        if (monthlyInterest == 0) {
            return (double) principal / numberOfPayments;
        }

        double growthFactor = Math.pow(1 + monthlyInterest, numberOfPayments);
        return principal * (monthlyInterest * growthFactor) / (growthFactor - 1);
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextInt()) {
                System.out.println("Enter a whole number.");
                scanner.next();
                continue;
            }

            int value = scanner.nextInt();
            if (value > 0) {
                return value;
            }

            System.out.println("Enter a value greater than 0.");
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextDouble()) {
                System.out.println("Enter a number.");
                scanner.next();
                continue;
            }

            double value = scanner.nextDouble();
            if (value >= 0) {
                return value;
            }

            System.out.println("Enter a value greater than or equal to 0.");
        }
    }
}
