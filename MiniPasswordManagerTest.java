public class MiniPasswordManagerTest {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println(
                    "Usage: java MiniPasswordManagerTest "
                            + "<pwdfile> <username> <password>");
            return;
        }
        try {
            String pwdFile = args[0];
            String username = args[1];
            String password = args[2];
            MiniPasswordManager.init(pwdFile);
            boolean result = MiniPasswordManager.checkPassword(
                    username, password);
            System.out.println(
                    "Password verification: "
                            + (result ? "SUCCESS" : "FAILED"));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
