package File;

import model.Expense;
import java.io.*;
import java.util.*;

public class FileUtil {

    public static void saveToFile(List<Expense> expenses) {
        try {
            FileWriter fw = new FileWriter("expenses.txt");
            for (Expense e : expenses) {
                fw.write(e.getCategory() + " " + e.getAmount() + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
