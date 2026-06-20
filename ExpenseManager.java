import java.util.ArrayList;

public class ExpenseManager {

    private ArrayList<Expense> expenses;

    public ExpenseManager() {
        expenses = FileHandler.loadExpenses();
    }

    public void addExpense(Expense expense) {

        expenses.add(expense);

        FileHandler.saveAllExpenses(expenses);
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public double getTotalExpense() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        return total;
    }

    public ArrayList<Expense> searchExpense(
            String keyword) {

        ArrayList<Expense> result =
                new ArrayList<>();

        for (Expense e : expenses) {

            if (e.getTitle()
                    .toLowerCase()
                    .contains(
                            keyword.toLowerCase())) {

                result.add(e);
            }
        }

        return result;
    }

    public void updateExpense(
            int index,
            Expense expense) {

        if(index >= 0 &&
           index < expenses.size()) {

            expenses.set(index,
                    expense);

            FileHandler.saveAllExpenses(
                    expenses);
        }
    }
}