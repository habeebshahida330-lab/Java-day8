package set-3;

public class ArmstrongNumber {
    
}

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int original = number;
        int temp = number;
        int digits = 0;
        int sum = 0;

        if (number < 0) {
            System.out.println("Not an Armstrong number");
        } else {
            do {
                digits++;
                temp = temp / 10;
            } while (temp > 0);

            temp = number;

            while (temp > 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp = temp / 10;
            }

            if (sum == original) {
                System.out.println("Armstrong number");
            } else {
                System.out.println("Not an Armstrong number");
            }
        }

        sc.close();
    }
}