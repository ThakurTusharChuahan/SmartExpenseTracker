import javax.swing.*;
import java.awt.*;

public class PieChartFrame extends JFrame {

    private ExpenseManager manager;

    public PieChartFrame(ExpenseManager manager) {

        this.manager = manager;

        setTitle("Expense Pie Chart");
        setSize(600, 500);
        setLocationRelativeTo(null);

        add(new PieChartPanel());

        setVisible(true);
    }

    class PieChartPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            double food = 0;
            double travel = 0;
            double shopping = 0;
            double education = 0;
            double other = 0;

            for (Expense e : manager.getExpenses()) {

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

            double total =
                    food + travel +
                    shopping +
                    education +
                    other;

            if (total == 0) {

                g.drawString(
                        "No Expense Data Available",
                        220,
                        250);

                return;
            }

            int startAngle = 0;

            int foodAngle =
                    (int)((food / total) * 360);

            int travelAngle =
                    (int)((travel / total) * 360);

            int shoppingAngle =
                    (int)((shopping / total) * 360);

            int educationAngle =
                    (int)((education / total) * 360);

            int otherAngle =
                    360 -
                    foodAngle -
                    travelAngle -
                    shoppingAngle -
                    educationAngle;

            g.setColor(Color.RED);
            g.fillArc(
                    150, 80,
                    250, 250,
                    startAngle,
                    foodAngle);

            startAngle += foodAngle;

            g.setColor(Color.BLUE);
            g.fillArc(
                    150, 80,
                    250, 250,
                    startAngle,
                    travelAngle);

            startAngle += travelAngle;

            g.setColor(Color.GREEN);
            g.fillArc(
                    150, 80,
                    250, 250,
                    startAngle,
                    shoppingAngle);

            startAngle += shoppingAngle;

            g.setColor(Color.ORANGE);
            g.fillArc(
                    150, 80,
                    250, 250,
                    startAngle,
                    educationAngle);

            startAngle += educationAngle;

            g.setColor(Color.MAGENTA);
            g.fillArc(
                    150, 80,
                    250, 250,
                    startAngle,
                    otherAngle);

            g.setColor(Color.BLACK);

            g.drawString("Food", 430, 120);
            g.setColor(Color.RED);
            g.fillRect(390, 110, 20, 20);

            g.setColor(Color.BLACK);
            g.drawString("Travel", 430, 150);
            g.setColor(Color.BLUE);
            g.fillRect(390, 140, 20, 20);

            g.setColor(Color.BLACK);
            g.drawString("Shopping", 430, 180);
            g.setColor(Color.GREEN);
            g.fillRect(390, 170, 20, 20);

            g.setColor(Color.BLACK);
            g.drawString("Education", 430, 210);
            g.setColor(Color.ORANGE);
            g.fillRect(390, 200, 20, 20);

            g.setColor(Color.BLACK);
            g.drawString("Other", 430, 240);
            g.setColor(Color.MAGENTA);
            g.fillRect(390, 230, 20, 20);
        }
    }
}