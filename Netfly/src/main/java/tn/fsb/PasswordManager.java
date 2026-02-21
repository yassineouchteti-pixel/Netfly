package tn.fsb;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordManager {

    // Define cost factor (10-31), higher is more secure but slower
    private static final int WORKLOAD = 12;

    // Hash a password
    public static String hashPassword(String password_plaintext) {
        String salt = BCrypt.gensalt(WORKLOAD);
        return BCrypt.hashpw(password_plaintext, salt);
    }

    // Verify a password against a hash
    public static boolean checkPassword(String password_plaintext, String stored_hash) {
        if(null == stored_hash || !stored_hash.startsWith("$2a$"))
            throw new IllegalArgumentException("Invalid hash format");
        return BCrypt.checkpw(password_plaintext, stored_hash);
    }
}

