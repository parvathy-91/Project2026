package Utils;

import java.io.*;

import java.util.Properties;

public class CredentialsUtil {

    private static final String FILE_PATH =
            "src/test/resources/testdata/credentials.properties";

    public static void saveCredentials(String email, String password) {

        try (FileOutputStream out = new FileOutputStream(FILE_PATH)) {

            Properties props = new Properties();
            props.setProperty("email", email);
            props.setProperty("password", password);

            props.store(out, "Test Credentials");

        } catch (Exception e) {
            throw new RuntimeException("Failed to save credentials", e);
        }
    }

    public static String getEmail() {
        return getProperty("email");
    }

    public static String getPassword() {
        return getProperty("password");
    }

    private static String getProperty(String key) {

        try (FileInputStream in =
                     new FileInputStream(FILE_PATH)) {

            Properties props = new Properties();
            props.load(in);
            return props.getProperty(key);

        } catch (Exception e) {
            throw new RuntimeException("Failed to read credentials", e);
        }
    }
}