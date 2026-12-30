import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       WELCOME TO JAVA BANK");
        System.out.println("======================================");

        // Get customer information
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        // Create Account object
        Account account = new Account(id, name);

        char choice=' ';

        // Menu loop
        do {

            System.out.println("\n========== BANKING MENU ==========");
            System.out.println("A. Check Balance");
            System.out.println("B. Deposit Money");
            System.out.println("C. Withdraw Money");
            System.out.println("D. Previous Transaction");
            System.out.println("E. Exit");
            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() != 1) {
                System.out.println("Invalid choice! Please enter A, B, C, D or E.");
                continue;
            }

            choice = input.charAt(0);

            switch (choice) {

                case 'A':
                    account.displayBalance();
                    break;

                case 'B':
                    System.out.print("Enter deposit amount: Rs. ");

                    try {
                        double depositAmount = Double.parseDouble(sc.nextLine());
                        account.deposit(depositAmount);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    }
                    break;

                case 'C':
                    System.out.print("Enter withdrawal amount: Rs. ");

                    try {
                        double withdrawAmount = Double.parseDouble(sc.nextLine());
                        account.withdraw(withdrawAmount);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number!");
                    }
                    break;

                case 'D':
                    account.getPreviousTransaction();
                    break;

                case 'E':
                    System.out.println("\nThank you for using Java Bank!");
                    System.out.println("Have a nice day!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 'E');

        sc.close();
    }
}