package utils;

import java.security.MessageDigest;

public class DigestUtils {
    public static byte[] SHA(byte[] bArr, int i){
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algorithm(i));
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            return new byte[0];
        }
    }
    private static String algorithm(int i) {
        if (i != 1) {
            if (i != 512) {
                return "SHA-256";
            }
            return "SHA-512";
        }
        return "SHA-1";
    }
}
