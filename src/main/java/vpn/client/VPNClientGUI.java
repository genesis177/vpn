package vpn.client;

import javax.swing.*;
import java.awt.*;

public class VPNClientGUI extends JFrame {

    // Поле для отображения статуса подключения
    private final JTextArea area = new JTextArea();

    public VPNClientGUI() {

        // Заголовок окна
        setTitle("VPN Клиент");

        // Размер окна
        setSize(500, 300);

        // Закрытие приложения при закрытии окна
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Размещение окна по центру экрана
        setLocationRelativeTo(null);

        // Запрет редактирования текста
        area.setEditable(false);

        // Кнопка подключения
        JButton button = new JButton("Подключиться");

        // Обработка нажатия кнопки
        button.addActionListener(e -> {

            // Вывод статуса подключения
            area.append("Подключение к серверу...\n");

            // Блокировка кнопки во время подключения
            button.setEnabled(false);

            // Запуск клиента в отдельном потоке
            new Thread(() -> {

                try {

                    // Создание клиента
                    VPNClient client = new VPNClient();

                    // Запуск клиента
                    client.start();

                    // Обновление GUI после успешного подключения
                    SwingUtilities.invokeLater(() -> {

                        area.append("Подключение успешно\n");
                        area.append("Зашифрованные сообщения отправлены\n");
                    });

                } catch (Exception ex) {

                    // Вывод ошибки подключения
                    SwingUtilities.invokeLater(() -> {

                        area.append("Ошибка подключения\n");
                        area.append(ex.getMessage() + "\n");
                    });

                } finally {

                    // Повторное включение кнопки
                    SwingUtilities.invokeLater(() -> {
                        button.setEnabled(true);
                    });
                }

            }).start();
        });

        // Добавление текстовой области с прокруткой
        add(new JScrollPane(area), BorderLayout.CENTER);

        // Добавление кнопки вниз окна
        add(button, BorderLayout.SOUTH);

        // Отображение окна
        setVisible(true);
    }

    public static void main(String[] args) {

        // Запуск GUI клиента
        new VPNClientGUI();
    }
}