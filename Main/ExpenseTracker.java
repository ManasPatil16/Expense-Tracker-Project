package Main;

import Service.ExpenseService;
import File.FileUtil;
import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();
        int choice;

        System.out.println("EXPENSE TRACKER SYSTEM");

        do {
            System.out.println("1. Add Expense");
            System.out.println("2. View Monthly Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Category: ");
                    String category = sc.next();
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    service.addExpense(category, amount);
                    break;

                case 2:
                    service.showMonthlyReport();
                    break;

                case 3:
                    FileUtil.saveToFile(service.getExpenses());
                    System.out.println("Data Saved. Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
