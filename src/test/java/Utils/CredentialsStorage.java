package Utils;

public class CredentialsStorage {

    private static String registeredEmail;
    private static String registeredPassword;

    // Store credentials
    public static void storeCredentials(String email, String password) {
        registeredEmail = email;
        registeredPassword = password;

        System.out.println("Stored Email: " + email);
        System.out.println("Stored Password: " + password);
    }

    // Get stored email
    public static String getRegisteredEmail() {
        return registeredEmail;
    }

    // Get stored password
    public static String getRegisteredPassword() {
        return registeredPassword;
    }

    // Clear stored data
    public static void clearCredentials() {
        registeredEmail = null;
        registeredPassword = null;
    }
}