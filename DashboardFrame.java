import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private ExpenseManager manager;

    private JTextField titleField;
    private JTextField amountField;
    private JTextField incomeField;
    private JTextField searchField;

    private JComboBox<String> categoryBox;

    private JTable table;
    private DefaultTableModel model;

    private JLabel totalLabel;
    private JLabel savingsLabel;

    private boolean darkMode = false;

    public DashboardFrame() {

        System.out.println("MY NEW DASHBOARD IS RUNNING");

        manager = new ExpenseManager();

        setTitle("💰 Smart Finance Manager");
        setSize(1900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        JPanel topPanel = new JPanel();
topPanel.setLayout(new GridLayout(2,1));

JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        titleField = new JTextField(10);
        amountField = new JTextField(8);
        incomeField = new JTextField(8);
        searchField = new JTextField(10);

        String[] categories = {
                "Food",
                "Travel",
                "Shopping",
                "Education",
                "Other"
        };

        categoryBox = new JComboBox<>(categories);

        JButton addBtn = new JButton("Add Expense");
        JButton editBtn = new JButton("Edit Selected");
        JButton deleteBtn = new JButton("Delete Selected");
        JButton searchBtn = new JButton("Search");
        JButton summaryBtn = new JButton("Summary");
        JButton reportBtn = new JButton("Export Report");
        JButton darkBtn = new JButton("Dark Mode");
        JButton logoutBtn = new JButton("Logout");
       

        JButton pieChartBtn = new JButton("Pie Chart");
JButton graphBtn = new JButton("Monthly Graph");

       // topPanel.add(new JLabel("Title"));
       // topPanel.add(titleField);

       // topPanel.add(new JLabel("Amount"));
       // topPanel.add(amountField);

       // topPanel.add(categoryBox);

       // topPanel.add(addBtn);

       // topPanel.add(new JLabel("Income"));
       // topPanel.add(incomeField);

       // topPanel.add(searchField);

       // topPanel.add(searchBtn);

       // topPanel.add(editBtn);
       // topPanel.add(deleteBtn);
       // topPanel.add(summaryBtn);
       // topPanel.add(reportBtn);
       // topPanel.add(darkBtn);
       // topPanel.add(logoutBtn);
       // topPanel.add(summaryBtn);
       // topPanel.add(pieChartBtn);
       // topPanel.add(graphBtn);

// **************--------------*********

row1.add(new JLabel("Title"));
row1.add(titleField);

row1.add(new JLabel("Amount"));
row1.add(amountField);

row1.add(categoryBox);

row1.add(addBtn);
row1.add(editBtn);
row1.add(deleteBtn);

row1.add(searchField);
row1.add(searchBtn);

row2.add(new JLabel("Income"));
row2.add(incomeField);

row2.add(summaryBtn);
row2.add(reportBtn);
row2.add(pieChartBtn);
row2.add(graphBtn);
row2.add(darkBtn);
row2.add(logoutBtn);

topPanel.add(row1);
topPanel.add(row2);

System.out.println(
    "TopPanel Components = "
    + topPanel.getComponentCount()
);

        // topPanel.setBackground(Color.YELLOW);
        // topPanel.setPreferredSize(
        //  new Dimension(1600,120));

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {
                "Title",
                "Amount",
                "Category"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        

        totalLabel =
                new JLabel("Total Expense : ₹0");

        savingsLabel =
                new JLabel("Savings : ₹0");

        bottomPanel.add(totalLabel);
        bottomPanel.add(Box.createHorizontalStrut(30));
        bottomPanel.add(savingsLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        // ADD EXPENSE

        logoutBtn.addActionListener(e -> {

    dispose();

    new LoginFrame();
});

        addBtn.addActionListener(e -> {

            try {

                String title =
                        titleField.getText();

                double amount =
                        Double.parseDouble(
                                amountField.getText());

                String category =
                        categoryBox.getSelectedItem()
                                .toString();

                Expense expense =
                        new Expense(
                                title,
                                amount,
                                category);

                manager.addExpense(expense);

                loadTable();

                titleField.setText("");
                amountField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter Valid Amount");
            }
        });

        // EDIT EXPENSE

        editBtn.addActionListener(e -> {

            int row =
                    table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a row first");

                return;
            }

            try {

                String title =
                        titleField.getText();

                double amount =
                        Double.parseDouble(
                                amountField.getText());

                String category =
                        categoryBox.getSelectedItem()
                                .toString();

                Expense expense =
                        new Expense(
                                title,
                                amount,
                                category);

                manager.updateExpense(
                        row,
                        expense);

                loadTable();

                JOptionPane.showMessageDialog(
                        this,
                        "Expense Updated");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Data");
            }
        });

        // DELETE

        deleteBtn.addActionListener(e -> {

            int row =
                    table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select Expense First");

                return;
            }

            manager.getExpenses().remove(row);

            FileHandler.saveAllExpenses(
                    manager.getExpenses());

            loadTable();
        });

        // SEARCH

        searchBtn.addActionListener(e -> {

            String keyword =
                    searchField.getText();

            model.setRowCount(0);

            for (Expense exp :
                    manager.searchExpense(keyword)) {

                model.addRow(
                        new Object[]{
                                exp.getTitle(),
                                exp.getAmount(),
                                exp.getCategory()
                        });
            }
        });

        // SUMMARY

        summaryBtn.addActionListener(
                e -> showSummary());

        // REPORT

        reportBtn.addActionListener(e -> {

            ReportGenerator
                    .exportReport(manager);

            JOptionPane.showMessageDialog(
                    this,
                    "ExpenseReport.txt Created");
        });

        pieChartBtn.addActionListener(e -> {

    new PieChartFrame(manager);
});

graphBtn.addActionListener(e -> {

    new GraphFrame(manager);
});

        // DARK MODE

        darkBtn.addActionListener(e -> {

            if (!darkMode) {

                table.setBackground(Color.BLACK);
                table.setForeground(Color.WHITE);

                darkMode = true;

            } else {

                table.setBackground(Color.WHITE);
                table.setForeground(Color.BLACK);

                darkMode = false;
            }
        });

        loadTable();

        setVisible(true);
    }

    private void loadTable() {

        model.setRowCount(0);

        for (Expense e :
                manager.getExpenses()) {

            model.addRow(
                    new Object[]{
                            e.getTitle(),
                            e.getAmount(),
                            e.getCategory()
                    });
        }

        totalLabel.setText(
                "Total Expense : ₹"
                        + manager.getTotalExpense());

        calculateSavings();
    }

    private void calculateSavings() {

        try {

            double income =
                    Double.parseDouble(
                            incomeField.getText());

            double savings =
                    income -
                    manager.getTotalExpense();

            savingsLabel.setText(
                    "Savings : ₹"
                            + savings);

        } catch (Exception e) {

            savingsLabel.setText(
                    "Savings : ₹0");
        }
    }

    private void showSummary() {

        double food = 0;
        double travel = 0;
        double shopping = 0;
        double education = 0;
        double other = 0;

        for (Expense e :
                manager.getExpenses()) {

            switch (e.getCategory()) {

                case "Food":
                    food += e.getAmount();
                    break;

                case "Travel":
                    travel += e.getAmount();
                    break;

                case "Shopping":
                    shopping += e.getAmount();
                    break;

                case "Education":
                    education += e.getAmount();
                    break;

                default:
                    other += e.getAmount();
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Food : ₹" + food +
                "\nTravel : ₹" + travel +
                "\nShopping : ₹" + shopping +
                "\nEducation : ₹" + education +
                "\nOther : ₹" + other
        );
    }
}