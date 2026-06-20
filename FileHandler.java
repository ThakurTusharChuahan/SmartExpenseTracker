import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static String getFileName() {

        String user =
                UserSession.getCurrentUser();

        return user + "_expenses.txt";
    }

    public static void saveAllExpenses(
            ArrayList<Expense> expenses) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    getFileName()));

            for (Expense e : expenses) {

                bw.write(e.toString());

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static ArrayList<Expense>
    loadExpenses() {

        ArrayList<Expense> expenses =
                new ArrayList<>();

        try {

            File file =
                    new File(
                            getFileName());

            if (!file.exists()) {

                return expenses;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    file));

            String line;

            while ((line =
                    br.readLine()) != null) {

                String[] data =
                        line.split(",");

                expenses.add(
                        new Expense(
                                data[0],
                                Double.parseDouble(
                                        data[1]),
                                data[2]
                        ));
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return expenses;
    }
}