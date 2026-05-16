package vpn.common;

import java.sql.*;

public class DatabaseManager {

    private final String dbName;

    public DatabaseManager(String dbName) {
        this.dbName = dbName;
        createTable();
    }

    // Подключение к SQLite базе данных
    private Connection connect() throws SQLException {

        return DriverManager.getConnection("jdbc:sqlite:" + dbName);
    }

    // Создание таблицы логов
    private void createTable() {

        // SQL-запрос создания таблицы
        String sql = "CREATE TABLE IF NOT EXISTS logs ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "message TEXT NOT NULL"
                + ");";

        try (

                // Подключение к базе данных
                Connection conn = connect();

                // Создание SQL statement
                Statement stmt = conn.createStatement()

        ) {

            // Выполнение SQL-запроса
            stmt.execute(sql);

        } catch (Exception e) {

            // Вывод ошибки в консоль
            e.printStackTrace();
        }
    }

    // Метод записи лога в базу данных
    public void log(String message) {

        // SQL-запрос вставки сообщения
        String sql = "INSERT INTO logs(message) VALUES(?)";

        try (

                // Подключение к базе данных
                Connection conn = connect();

                // Подготовка SQL-запроса
                PreparedStatement pstmt = conn.prepareStatement(sql)

        ) {

            // Установка текста сообщения
            pstmt.setString(1, message);

            // Выполнение запроса
            pstmt.executeUpdate();

        } catch (Exception e) {

            // Вывод ошибки в консоль
            e.printStackTrace();
        }
    }

    // Получение всех логов из базы данных
    public ResultSet getLogs() throws Exception {

        // Подключение к базе данных
        Connection conn = connect();

        // Создание SQL statement
        Statement stmt = conn.createStatement();

        // Выполнение SQL-запроса и возврат результата
        return stmt.executeQuery("SELECT * FROM logs");
    }
}