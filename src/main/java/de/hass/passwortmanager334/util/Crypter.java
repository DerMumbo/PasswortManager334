package de.hass.passwortmanager334.util;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Base64;

import static de.hass.passwortmanager334.util.Logger.log;

public class Crypter {

    private static final String ALGO = "AES/GCM/NoPadding";
    private static GCMParameterSpec iv;

    public static SecretKey getKeyFromPassword(String password, String salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt.getBytes(), 65536, 256);
        SecretKey secret = new SecretKeySpec(factory.generateSecret(spec)
                .getEncoded(), "AES");
        return secret;
    }

    public static GCMParameterSpec generateIv() {
        if(iv == null){
            byte[] bytes = {00,00,00,00,00,00,00,00,00,00,00,00};
            iv = new GCMParameterSpec(128, bytes);
        }
        return iv;
    }
    public static byte[] encrypt(String input, SecretKey key)
            throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidAlgorithmParameterException, InvalidKeyException,
            BadPaddingException, IllegalBlockSizeException {
        GCMParameterSpec iv = generateIv();
        Cipher cipher = Cipher.getInstance(ALGO);
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);
        byte[] inputB = input.getBytes(StandardCharsets.UTF_8);
        return cipher.doFinal(inputB);
    }

    public static String decrypt(byte[] cipherText, SecretKey key)
            throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidAlgorithmParameterException, InvalidKeyException,
            BadPaddingException, IllegalBlockSizeException {
        GCMParameterSpec iv = generateIv();
        Cipher cipher = Cipher.getInstance(ALGO);
        cipher.init(Cipher.DECRYPT_MODE, key, iv);
        //byte[] bytes = cipherText.getBytes(StandardCharsets.UTF_8);
        byte[] plainText = cipher.doFinal(cipherText);
        return new String(plainText);
    }
}
