package br.com.cofre.security;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class PasswordCipher {
    private PasswordCipher() {
    }

    public static String encrypt(String senha) {
        String invertida = new StringBuilder(senha == null ? "" : senha).reverse().toString();
        return Base64.getEncoder().encodeToString(invertida.getBytes(StandardCharsets.UTF_8));
    }

    public static String decrypt(String senhaCriptografada) {
        if (senhaCriptografada == null || senhaCriptografada.isBlank()) {
            return "";
        }
        byte[] decoded = Base64.getDecoder().decode(senhaCriptografada);
        String invertida = new String(decoded, StandardCharsets.UTF_8);
        return new StringBuilder(invertida).reverse().toString();
    }
}
