import java.util.Scanner;

public class acp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username = "";
        String password = "";
        double balance = 0;
        boolean loggedIn = false;

        while (true) {
            System.out.println("\n=== Codingal Banking Services ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Create username: ");
                username = sc.next();
                System.out.print("Create password: ");
                password = sc.next();
                System.out.println("Registration successful!");

            } else if (choice == 2) {
                System.out.print("Enter username: ");
                String user = sc.next();
                System.out.print("Enter password: ");
                String pass = sc.next();

                if (user.equals(username) && pass.equals(password) && !username.isEmpty()) {
                    loggedIn = true;
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Invalid username or password!");
                }

            } else if (choice == 3) {
                if (loggedIn) {
                    System.out.print("Enter amount to deposit: ");
                    double amount = sc.nextDouble();

                    if (amount > 0) {
                        balance += amount;
                        System.out.println("Deposit successful!");
                    } else {
                        System.out.println("Invalid amount!");
                    }
                } else {
                    System.out.println("Please login first!");
                }

            } else if (choice == 4) {
                if (loggedIn) {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = sc.nextDouble();

                    if (amount > 0 && amount <= balance) {
                        balance -= amount;
                        System.out.println("Withdrawal successful!");
                    } else {
                        System.out.println("Invalid amount or insufficient balance!");
                    }
                } else {
                    System.out.println("Please login first!");
                }

            } else if (choice == 5) {
                if (loggedIn) {
                    System.out.println("Your balance: " + balance);
                } else {
                    System.out.println("Please login first!");
                }

            } else if (choice == 6) {
                System.out.println("Thank you for using Codingal Banking Services!");
                break;

            } else {
                System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
}