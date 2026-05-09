import java.util.Scanner;

public class App {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // banking program

        boolean isRunning = true;
        int choice;
        double balance = 10.99;
        while (isRunning) {
            System.out.println("****************");
            System.out.println("Banking program");
            System.out.println("************");
            System.out.println("1.Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("**********");
            System.out.print("Enter your choice (1-4):");
            choice = scanner.nextInt();
            switch (choice) {
                case 1 -> showbalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance = withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice");
            }

        }

        scanner.close();
    }

    static void showbalance(double balance) {
        System.out.println("*********");
        System.out.printf("$ %.2f\n", balance);
    }

    static double deposit() {
        double amount;
        System.out.println("Enter an amount to be deposited:");
        amount = scanner.nextDouble();
        if (amount < 0) {
            System.out.println("Amount can't be negative");
            return 0;
        } else
            return amount;
    }

    }

    static double withdraw(double balance) {
        double amount;
        System.out.println("Enter the amount to be withdrawn:");
        amount = scanner.nextDouble();
        if (amount > balance) {
            System.out.println("Insufficient Funds.");
            return 0;
        } else if (amount < 0) {
            System.out.println("Amount can't be negative.");
            return 0;
        } else {
            return amount;
        }
    }
}
