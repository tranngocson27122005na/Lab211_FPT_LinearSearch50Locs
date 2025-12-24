package validation;

import java.util.Scanner;

public class Validation {

    private static final Scanner sc = new Scanner(System.in);

    public static int checkInput() {
        while (true) {
            try {
                int number = sc.nextInt();
                if (number <= 0) {
                    System.err.println("Number of array. Enter number again: ");
                    continue;
                }
                return number;
            } catch (Exception e) {
                System.err.println("Please enter number again: ");
                sc.nextLine();
            }
        }
    }

    public static int checkValue() {
        while (true) {
            try {
                int value = sc.nextInt();
                return value;
            } catch (Exception e) {
                System.err.println("Please enter number !. Try again: ");
                sc.nextLine();
            }
        }
    }
    
    
}
