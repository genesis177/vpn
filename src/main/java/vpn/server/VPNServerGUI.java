package vpn.server;

import javax.swing.*;
import java.awt.*;

public class VPNServerGUI extends JFrame {

    public VPNServerGUI() {

        // Заголовок окна
        setTitle("VPN Сервер");

        // Размер окна
        setSize(400, 200);

        // Закрытие приложения при закрытии окна
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Размещение окна по центру экрана
        setLocationRelativeTo(null);

        // Текстовая область для отображения информации
        JTextArea area = new JTextArea();

        // Запрет редактирования текста
        area.setEditable(false);

        // Добавление области с прокруткой
        add(new JScrollPane(area), BorderLayout.CENTER);

        // Отображение окна
        setVisible(true);

        // Запуск сервера в отдельном потоке
        new Thread(() -> {

            // Создание сервера
            VPNServer server = new VPNServer();

            server.start();

        }).start();
    }

    public static void main(String[] args) {

        // Запуск GUI сервера
        new VPNServerGUI();
    }
}