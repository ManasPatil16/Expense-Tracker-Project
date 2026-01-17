package Service;

import model.Expense;
import java.util.*;

public class ExpenseService {

    private ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(String category, double amount) {
        expenses.add(new Expense(category, amount));
        System.out.println("Expense Added Successfully!\n");
    }

    public void showMonthlyReport() {
        HashMap<String, Double> report = new HashMap<>();

        for (Expense e : expenses) {
            report.put(
                    e.getCategory(),
                    report.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
            );
        }

        System.out.println("\nMONTHLY EXPENSE REPORT");
        System.out.println("----------------------");
        for (String key : report.keySet()) {
            System.out.println(key + ": ₹" + report.get(key));
        }
        System.out.println();
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }
}
