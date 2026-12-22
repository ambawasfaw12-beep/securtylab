import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Hashtable;
import java.security.MessageDigest;

public class MiniPasswordManager {

    private static String computeSHA(String preimage) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(preimage.getBytes("UTF-8"));
        byte raw[] = md.digest();
        return java.util.Base64.getEncoder().encodeToString(raw);
    }

    /** dUserMap is a Hashtable keyed by username */
    private static Hashtable<String, String> dUserMap;
    /** Location of the password file on disk */
    private static String dPwdFile;

    public static void add(String username, String password) throws Exception {
        dUserMap.put(username, computeSHA(password));
    }

    public static boolean checkPassword(String username, String password) {
        try {
            String t = (String) dUserMap.get(username);
            return (t == null) ? false : t.equals(computeSHA(password));
        } catch (Exception e) {
            return false;
        }
    }

    /* Password file management operations follow */
    public static void init(String pwdFile) throws Exception {
        dUserMap = MiniPasswordFile.load(pwdFile);
        dPwdFile = pwdFile;
    }

    public static void flush() throws Exception {
        MiniPasswordFile.store(dPwdFile, dUserMap);
    }

    public static void main(String argv[]) {
        String pwdFile = null;
        String userName = null;
        try {
            pwdFile = argv[0];
            userName = argv[1];
            init(pwdFile);
            System.out.print(
                    "Enter new password for " + userName + ": ");
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in));
            String password = br.readLine();
            add(userName, password);
            flush();
            System.out.println("Password saved successfully.");
        } catch (Exception e) {
            if ((pwdFile != null) && (userName != null)) {
                System.err.println(
                        "Error: Could not read or write " + pwdFile);
            } else {
                System.err.println(
                        "Usage: java MiniPasswordManager "
                                + "<pwdfile> <username>");
            }
        }
    }
}
