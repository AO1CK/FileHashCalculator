// util/HashCalculator.java
package util;

import model.HashResult;
import java.io.*;
import java.security.MessageDigest;

public class HashCalculator {

    public static HashResult calculateHash(File file, String algorithm) throws Exception {
        long startTime = System.currentTimeMillis();

        MessageDigest digest = MessageDigest.getInstance(algorithm);

        try (FileInputStream fis = new FileInputStream(file);
             BufferedInputStream bis = new BufferedInputStream(fis)) {

            byte[] buffer = new byte[8192];
            int bytesRead;

            while ((bytesRead = bis.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
        }

        byte[] hashBytes = digest.digest();
        String hashValue = bytesToHex(hashBytes);

        long endTime = System.currentTimeMillis();
        long calculationTime = endTime - startTime;

        return new HashResult(
                file.getAbsolutePath(),
                file.length(),
                algorithm,
                hashValue,
                calculationTime
        );
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
}
