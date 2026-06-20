import javax.swing.*;
import java.awt.*;

public class GraphFrame extends JFrame {

    private ExpenseManager manager;

    public GraphFrame(ExpenseManager manager) {

        this.manager = manager;

        setTitle("Expense Graph");
        setSize(700, 500);
        setLocationRelativeTo(null);

        add(new GraphPanel());

        setVisible(true);
    }

    class GraphPanel extends JPanel {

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

            int baseY = 400;

            g.drawLine(50, 50, 50, baseY);
            g.drawLine(50, baseY, 650, baseY);

            drawBar(g, "Food", 100, food, Color.RED);
            drawBar(g, "Travel", 200, travel, Color.BLUE);
            drawBar(g, "Shopping", 300, shopping, Color.GREEN);
            drawBar(g, "Education", 400, education, Color.ORANGE);
            drawBar(g, "Other", 500, other, Color.MAGENTA);
        }

        private void drawBar(
                Graphics g,
                String label,
                int x,
                double amount,
                Color color) {

            int height =
                    (int)(amount / 10);

            if (height > 300) {
                height = 300;
            }

            g.setColor(color);

            g.fillRect(
                    x,
                    400 - height,
                    60,
                    height);

            g.setColor(Color.BLACK);

            g.drawString(
                    label,
                    x,
                    420);

            g.drawString(
                    "₹" + amount,
                    x,
                    390 - height);
        }
    }
}