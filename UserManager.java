import java.io.*;

public class UserManager {

    private static final String FILE_NAME =
            "users.txt";

    public static boolean registerUser(
            String username,
            String password) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    FILE_NAME,
                                    true));

            bw.write(
                    username + "," + password);

            bw.newLine();

            bw.close();

            return true;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public static boolean validateUser(
            String username,
            String password) {

        try {

            File file =
                    new File(FILE_NAME);

            if(!file.exists()) {
                return false;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while((line =
                    br.readLine()) != null) {

                String[] data =
                        line.split(",");

                if(data[0].equals(username)
                        &&
                        data[1].equals(password)) {

                    br.close();

                    return true;
                }
            }

            br.close();

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}