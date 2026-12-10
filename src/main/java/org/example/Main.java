package org.example;
import org.example.AccountDAO;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AccountDAO dao = new AccountDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. View All Accounts");
            System.out.println("4. Update Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Transfer Funds");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    dao.createAccount(
                            new account(0, name, balance));

                    break;

                case 2:

                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    dao.getAccount(id);

                    break;

                case 3:

                    dao.getAllAccounts();

                    break;

                case 4:

                    System.out.print("Enter Account ID: ");
                    int upId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Holder Name: ");
                    String holder = sc.nextLine();

                    System.out.print("Enter New Balance: ");
                    double bal = sc.nextDouble();

                    dao.updateAccount(
                            upId,
                            holder,
                            bal);

                    break;

                case 5:

                    System.out.print("Enter Account ID: ");
                    int delId = sc.nextInt();

                    dao.deleteAccount(delId);

                    break;

                case 6:

                    System.out.print("Sender Account ID: ");
                    int sender = sc.nextInt();

                    System.out.print("Receiver Account ID: ");
                    int receiver = sc.nextInt();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();

                    dao.transferFunds(
                            sender,
                            receiver,
                            amount);

                    break;

                case 7:

                    System.out.println("Thank You...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}