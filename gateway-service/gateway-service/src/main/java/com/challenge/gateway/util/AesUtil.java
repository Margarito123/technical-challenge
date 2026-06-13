package com.challenge.gateway.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AesUtil {

    private static final String ALGORITHM = "AES";

    @Value("${aes.secret-key}")
    private String secretKey;

    public String encrypt(String plainText) {

        try {

            SecretKeySpec keySpec =
                    new SecretKeySpec(
                            secretKey.getBytes(
                                    StandardCharsets.UTF_8
                            ),
                            ALGORITHM
                    );

            Cipher cipher =
                    Cipher.getInstance(ALGORITHM);

            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    keySpec
            );

            byte[] encrypted =
                    cipher.doFinal(
                            plainText.getBytes(
                                    StandardCharsets.UTF_8
                            )
                    );

            return Base64.getEncoder()
                    .encodeToString(encrypted);

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Error encrypting text"
            );
        }
    }

    public String decrypt(String encryptedText) {

        try {

            SecretKeySpec keySpec =
                    new SecretKeySpec(
                            secretKey.getBytes(
                                    StandardCharsets.UTF_8
                            ),
                            ALGORITHM
                    );

            Cipher cipher =
                    Cipher.getInstance(ALGORITHM);

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    keySpec
            );

            byte[] decrypted =
                    cipher.doFinal(
                            Base64.getDecoder()
                                    .decode(encryptedText)
                    );

            return new String(
                    decrypted,
                    StandardCharsets.UTF_8
            );

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Error decrypting text"
            );
        }
    }
}