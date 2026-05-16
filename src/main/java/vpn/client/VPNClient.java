package vpn.client;

import vpn.common.AESUtil;
import vpn.common.Config;
import vpn.common.DatabaseManager;

import javax.crypto.SecretKey;
import java.io.DataOutputStream;
import java.net.Socket;

public class VPNClient {

    // Подключение к базе данных клиента
    private final DatabaseManager db = new DatabaseManager(Config.CLIENT_DB);

    // Метод запуска клиента
    public void start() {

        try {

            // Подключение к серверу
            Socket socket = new Socket(Config.HOST, Config.PORT);

            // Запись лога о подключении
            db.log("Подключено к серверу");

            // Поток отправки данных серверу
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Генерация AES-ключа
            SecretKey key = AESUtil.generateKey();

            // Получение байтов ключа
            byte[] keyBytes = key.getEncoded();

            // Отправка длины ключа
            out.writeInt(keyBytes.length);

            // Отправка ключа серверу
            out.write(keyBytes);

            // Запись лога об отправке ключа
            db.log("AES-ключ отправлен");

            // Цикл отправки сообщений
            for (int i = 1; i <= 5; i++) {

                // Исходное сообщение
                String message = "Зашифрованное сообщение " + i;

                // Шифрование сообщения
                String encrypted = AESUtil.encrypt(message, key);

                // Отправка зашифрованного сообщения
                out.writeUTF(encrypted);

                // Логирование отправленного сообщения
                db.log("Отправлено зашифрованное сообщение: " + message);

                // Задержка 1 секунда
                Thread.sleep(1000);
            }

            // Закрытие потока
            out.close();

            // Закрытие socket
            socket.close();

        } catch (Exception e) {

            // Вывод ошибки в консоль
            e.printStackTrace();
        }
    }
}