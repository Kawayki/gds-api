package com.csg.auth.utils;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Component
public class Sm4Utils {

    @Value("${auth.sm4}")
    private String sm4Key = "";
    private static final String iv = "";
    private static final boolean hexString = false;
    private static final Pattern P = Pattern.compile("\\s*|\t|\r|\n");

    public Sm4Utils() {
    }

    public String encryptData_ECB(String plainText) throws Exception{
        Sm4Context ctx = new Sm4Context();
        ctx.isPadding = true;
        ctx.mode = 1;
        byte[] keyBytes;
        if (hexString) {
            keyBytes = Util.hexStringToBytes(sm4Key);
        } else {
            keyBytes = sm4Key.getBytes();
        }

        Sm4 sm4 = new Sm4();
        sm4.sm4_setkey_enc(ctx, keyBytes);
        byte[] encrypted = sm4.sm4_crypt_ecb(ctx, plainText.getBytes(StandardCharsets.UTF_8));
        String cipherText = (Base64.getEncoder()).encodeToString(encrypted);
        if (cipherText != null && cipherText.trim().length() > 0) {
            Matcher m = P.matcher(cipherText);
            cipherText = m.replaceAll("");
        }
        return cipherText;
    }

    public String decryptData_ECB(String cipherText) throws Exception{
        Sm4Context ctx = new Sm4Context();
        ctx.isPadding = true;
        ctx.mode = 0;
        byte[] keyBytes;
        if (hexString) {
            keyBytes = Util.hexStringToBytes(sm4Key);
        } else {
            keyBytes = sm4Key.getBytes();
        }

        Sm4 sm4 = new Sm4();
        sm4.sm4_setkey_dec(ctx, keyBytes);
        byte[] decrypted = sm4.sm4_crypt_ecb(ctx, (Base64.getDecoder()).decode(cipherText));
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    public String encryptData_CBC(String plainText, String secretKey) throws Exception{
        Sm4Context ctx = new Sm4Context();
        ctx.isPadding = true;
        ctx.mode = 1;
        byte[] keyBytes;
        byte[] ivBytes;
        if (hexString) {
            keyBytes = Util.hexStringToBytes(secretKey);
            ivBytes = Util.hexStringToBytes(iv);
        } else {
            keyBytes = secretKey.getBytes();
            ivBytes = iv.getBytes();
        }

        Sm4 sm4 = new Sm4();
        sm4.sm4_setkey_enc(ctx, keyBytes);
        byte[] encrypted = sm4.sm4_crypt_cbc(ctx, ivBytes, plainText.getBytes("UTF-8"));
        String cipherText = (Base64.getEncoder()).encodeToString(encrypted);
        if (cipherText != null && cipherText.trim().length() > 0) {
            Matcher m = P.matcher(cipherText);
            cipherText = m.replaceAll("");
        }

        return cipherText;
    }

    public String decryptData_CBC(String cipherText, String secretKey) throws Exception{
        Sm4Context ctx = new Sm4Context();
        ctx.isPadding = true;
        ctx.mode = 0;
        byte[] keyBytes;
        byte[] ivBytes;
        if (hexString) {
            keyBytes = Util.hexStringToBytes(secretKey);
            ivBytes = Util.hexStringToBytes(iv);
        } else {
            keyBytes = secretKey.getBytes();
            ivBytes = iv.getBytes();
        }

        Sm4 sm4 = new Sm4();
        sm4.sm4_setkey_dec(ctx, keyBytes);
        byte[] decrypted = sm4.sm4_crypt_cbc(ctx, ivBytes, (Base64.getDecoder()).decode(cipherText));
        return new String(decrypted, "UTF-8");
    }
}