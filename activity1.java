import java.util.Scanner;

public class activity1 {
    public static void main(String[] args) {
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];
        String[] accountName = new String[1000];
        int option, size = 100;

        while (infiniteLoop){
            System.out.println("Welcome to the bank");
            System.out.println("Bank Menu:");
            System.out.println("Select an option:");
            System.out.println("1: Add Customer");
            System.out.println("2: Change Customer Name");
            System.out.println("3: Check Account Balance");
            System.out.println("4: Update Account Balance");
            System.out.println("5: Summary of All Accounts");
            System.out.println("6: Quit");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter an option:");
            option = sc.nextInt();
            if (option == 1){
                System.out.println("\nAdd Customer Menu: ");
                sc.nextLine();

                System.out.print("\nEnter Customer Name: ");
                String name = sc.nextLine();
                accountName[size] = name;
                System.out.print("Enter Opening Balance: ");
                double amt = sc.nextDouble();
                accountBalance[size] = amt;

                System.out.println("Account created successfully \n");
                System.out.println("Account details: \n");
                System.out.println("Account number: " + (size));
                System.out.println("Account name: " + accountName[size]);
                System.out.println("Account balance: " + accountBalance[size] + "Rp \n");

                size = size + 1;
            } else if (option == 2){
                System.out.println("\nChange Customer Name Menu");
                System.out.print("\nEnter Your Account Number: ");

                int accountIndex;
                String temp;

                accountIndex = sc.nextInt();
                sc.nextLine();

                if (accountIndex > size){
                    System.out.println("Account does not exist");
                } else{
                    temp = accountName[accountIndex];
                    System.out.print("Enter the new name: ");
                    String name =sc.nextLine();
                    accountName[accountIndex] = name;
                    System.out.println("Name has succesfully changed from " + temp + " to " + name + "\n");
                }
            } else if (option == 3){
                System.out.println("\nCheck Account Balance Menu");
                System.out.print("\nEnter Your Account Number: ");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size){
                    System.out.println("Account does not exist");
                } else{
                    System.out.println(accountName[accountIndex] + "your balance is " + accountBalance[accountIndex] + "Rp.");
                }
            } else if (option == 4){
                System.out.println("\nUpdate Account Balance Menu");
                System.out.print("\nEnter Your Account Number:: ");

                int accountIndex;
                double temp;

                accountIndex = sc.nextInt();
                sc.nextLine();

                if (accountIndex > size) {
                    System.out.println("Account does not exist");
                } else {
                    temp = accountBalance[accountIndex];
                    System.out.print("Enter the new balance: ");
                    double amt = sc.nextDouble();
                    accountBalance[accountIndex] = amt;
                    System.out.println("Balance has succesfully changed from " + temp + " to " + amt + "\n");
                }
            }
        }
    }
}