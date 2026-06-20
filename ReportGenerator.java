import java.io.*;

public class ReportGenerator {

    public static void exportReport(
            ExpenseManager manager) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    "ExpenseReport.txt"));

            bw.write(
                    "SMART FINANCE MANAGER REPORT");

            bw.newLine();
            bw.newLine();

            for(Expense e :
                    manager.getExpenses()) {

                bw.write(
                        e.getTitle()
                                + " | ₹"
                                + e.getAmount()
                                + " | "
                                + e.getCategory());

                bw.newLine();
            }

            bw.newLine();

            bw.write(
                    "TOTAL EXPENSE = ₹"
                            + manager.getTotalExpense());

            bw.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}