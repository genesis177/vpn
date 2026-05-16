package vpn.common;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESUtil {

    // Генерация AES-ключа
    public static SecretKey generateKey() throws Exception {

        // Создание генератора ключей AES
        KeyGenerator generator = KeyGenerator.getInstance("AES");

        // Установка размера ключа
        generator.init(128);

        // Генерация и возврат ключа
        return generator.generateKey();
    }

    // Метод шифрования данных
    public static String encrypt(String data, SecretKey key) throws Exception {

        // Создание AES cipher
        Cipher cipher = Cipher.getInstance("AES");

        // Инициализация cipher для шифрования
        cipher.init(Cipher.ENCRYPT_MODE, key);

        // Шифрование данных
        byte[] encrypted = cipher.doFinal(data.getBytes());

        // Возврат зашифрованной строки в Base64
        return Base64.getEncoder().encodeToString(encrypted);
    }

    // Метод расшифровки данных
    public static String decrypt(String encryptedData, SecretKey key) throws Exception {

        // Создание AES cipher
        Cipher cipher = Cipher.getInstance("AES");

        // Инициализация cipher для расшифровки
        cipher.init(Cipher.DECRYPT_MODE, key);

        // Декодирование Base64
        byte[] decoded = Base64.getDecoder().decode(encryptedData);

        // Расшифровка и возврат строки
        return new String(cipher.doFinal(decoded));
    }

    // Создание AES-ключа из массива байтов
    public static SecretKey keyFromBytes(byte[] data) {

        return new SecretKeySpec(data, 0, data.length, "AES");
    }
}