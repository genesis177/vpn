package vpn.logs;

import vpn.common.Config;
import vpn.common.DatabaseManager;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class LogReaderGUI extends JFrame {

    // Поле для отображения логов
    private final JTextArea area = new JTextArea();

    public LogReaderGUI() {

        // Заголовок окна
        setTitle("Логи VPN");

        // Размер окна
        setSize(600, 400);

        // Закрытие приложения при закрытии окна
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Размещение окна по центру экрана
        setLocationRelativeTo(null);

        // Запрет редактирования текста
        area.setEditable(false);

        // Кнопка обновления логов
        JButton refresh = new JButton("Обновить логи");

        // Обработка нажатия кнопки
        refresh.addActionListener(e -> loadLogs());

        // Добавление текстовой области с прокруткой
        add(new JScrollPane(area), BorderLayout.CENTER);

        // Добавление кнопки вниз окна
        add(refresh, BorderLayout.SOUTH);

        // Отображение окна
        setVisible(true);
    }

    // Метод загрузки логов
    private void loadLogs() {

        try {

            // Очистка текста
            area.setText("");

            // Подключение к базам данных
            DatabaseManager serverDB = new DatabaseManager(Config.SERVER_DB);
            DatabaseManager clientDB = new DatabaseManager(Config.CLIENT_DB);

            // Заголовок серверных логов
            area.append("===== ЛОГИ СЕРВЕРА =====\n");

            // Получение логов сервера
            ResultSet serverLogs = serverDB.getLogs();

            // Вывод серверных логов
            while (serverLogs.next()) {
                area.append(serverLogs.getString("message") + "\n");
            }

            // Заголовок клиентских логов
            area.append("\n===== ЛОГИ КЛИЕНТА =====\n");

            // Получение логов клиента
            ResultSet clientLogs = clientDB.getLogs();

            // Вывод клиентских логов
            while (clientLogs.next()) {
                area.append(clientLogs.getString("message") + "\n");
            }

        } catch (Exception e) {

            // Вывод ошибки в консоль
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        // Запуск GUI
        new LogReaderGUI();
    }
}