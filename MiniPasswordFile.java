import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Hashtable;

public class MiniPasswordFile {

    /* Load password records from the password file */
    public static Hashtable<String, String> load(
            String pwdFile) throws Exception {
        Hashtable<String, String> map = new Hashtable<>();
        File file = new File(pwdFile);
        // If the file does not exist, start with an empty Hashtable.
        if (!file.exists()) {
            return map;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String username = parts[0];
                    String password = parts[1];
                    map.put(username, password);
                }
            }
        }
        return map;
    }

    /* Store password records in the password file */
    public static void store(
            String pwdFile,
            Hashtable<String, String> map) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(pwdFile))) {
            for (String username : map.keySet()) {
                String password = map.get(username);
                pw.println(username + ":" + password);
            }
        }
    }
}
