package com.capacita_brasil.comnectar.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

public class HashUtil {

    // SALT KEY
    private static final String SALT = "admin";

    public static String generateHashId(String doc) {
        if (doc == null) return null;

        try {
            // Clean formatting (digits only)
            String cleanDoc = doc.replaceAll("\\D", "");

            // SHA-256
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] shaHash = sha256.digest(cleanDoc.getBytes(StandardCharsets.UTF_8));

            // HexFormat conversion
            String shaHex = HexFormat.of().formatHex(shaHash);

            // MD5 (SHA + SALT)
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] finalHash = md5.digest((shaHex + SALT).getBytes(StandardCharsets.UTF_8));

            return HexFormat.of().formatHex(finalHash);

        } catch (Exception e) {
            throw new RuntimeException("Erro crítico ao gerar o ID Hash", e);
        }
    }
}