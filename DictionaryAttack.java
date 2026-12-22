import java.io.BufferedReader;
import java.io.FileReader;
import java.security.MessageDigest;
import java.util.Base64;

public class DictionaryAttack {
    private static String computeSHA(String password)
            throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] raw = md.digest(password.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(raw);
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println(
                    "Usage: java DictionaryAttack <hashfile> <dictionaryfile>");
            return;
        }
        String hashFile = args[0];
        String dictionaryFile = args[1];
        try {
            BufferedReader hashReader = new BufferedReader(new FileReader(hashFile));
            String record = hashReader.readLine();
            hashReader.close();
            if (record == null || !record.contains(":")) {
                System.out.println("Invalid password file.");
                return;
            }
            String[] parts = record.split(":", 2);
            String username = parts[0];
            String storedHash = parts[1];
            System.out.println("Offline Dictionary Attack");
            System.out.println("Target username: " + username);
            System.out.println("Trying dictionary passwords...");
            BufferedReader dictionaryReader = new BufferedReader(
                    new FileReader(dictionaryFile));
            String candidate;
            boolean found = false;
            while ((candidate = dictionaryReader.readLine()) != null) {
                String candidateHash = computeSHA(candidate);
                if (candidateHash.equals(storedHash)) {
                    System.out.println(
                            "Password found: " + candidate);
                    found = true;
                    break;
                }
            }
            dictionaryReader.close();
            if (!found) {
                System.out.println(
                        "Password not found in dictionary.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
