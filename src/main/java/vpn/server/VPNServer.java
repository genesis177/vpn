package vpn.server;

import vpn.common.AESUtil;
import vpn.common.Config;
import vpn.common.DatabaseManager;

import javax.crypto.SecretKey;
import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class VPNServer {

    // Подключение к базе данных сервера
    private final DatabaseManager db = new DatabaseManager(Config.SERVER_DB);

    // Метод запуска сервера
    public void start() {

        try {

            // Создание серверного socket
            ServerSocket serverSocket = new ServerSocket(Config.PORT);

            // Логирование запуска сервера
            db.log("Сервер запущен на порту " + Config.PORT);

            // Вывод информации в консоль
            System.out.println("Сервер запущен...");

            // Ожидание подключения клиента
            Socket socket = serverSocket.accept();

            // Логирование подключения клиента
            db.log("Клиент подключен");

            // Поток получения данных от клиента
            DataInputStream in = new DataInputStream(socket.getInputStream());

            // Получение длины AES-ключа
            int keyLength = in.readInt();

            // Создание массива байтов для ключа
            byte[] keyBytes = new byte[keyLength];

            // Чтение ключа
            in.readFully(keyBytes);

            // Создание AES-ключа из байтов
            SecretKey key = AESUtil.keyFromBytes(keyBytes);

            // Логирование получения ключа
            db.log("AES-ключ получен");

            // Цикл получения сообщений
            while (socket.isConnected()) {

                try {

                    // Получение зашифрованного сообщения
                    String encryptedMessage = in.readUTF();

                    // Расшифровка сообщения
                    String decrypted = AESUtil.decrypt(encryptedMessage, key);

                    // Логирование расшифрованного сообщения
                    db.log("Получено: " + decrypted);

                    // Вывод сообщения в консоль
                    System.out.println("Клиент: " + decrypted);

                } catch (java.io.EOFException e) {

                    // Логирование отключения клиента
                    db.log("Клиент отключился");

                    // Вывод информации в консоль
                    System.out.println("Клиент отключился");

                    // Выход из цикла
                    break;
                }
            }

        } catch (Exception e) {

            // Вывод ошибки в консоль
            e.printStackTrace();
        }
    }
}