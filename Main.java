import java.text.NumberFormat;
import java.util.Date;
import java.util.Scanner;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        final byte monthYear = 12;
        Scanner scanner = new Scanner(System.in);


        System.out.print("Principal ($1k - $1M): ");
        double principal = scanner.nextDouble();
        if (principal < 1000)
            System.out.println("Enter a number between 1 and 1000");
        else if (principal > 1000 && principal < 10000)
            System.out.print("Annual interest rate: ");
        double annualInterestRate = scanner.nextDouble();
        double interestRate = (annualInterestRate/monthYear) / 100;
        System.out.print("Period (Years): ");
        int period = scanner.nextInt();
        int numberOfPayments = period * monthYear;

        double mortgage = principal * (interestRate * Math.pow(1 + interestRate, numberOfPayments)) /
                (Math.pow(1 + interestRate, numberOfPayments) - 1);
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        System.out.println("Mortgage: " + currency.format(mortgage));

        scanner.close();




    }
}

