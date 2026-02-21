package lk.ijse.dbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/gym_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "mysql";

    private static DBConnection dbc;
    private final Connection connection;

    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }


    public static DBConnection getInstance()throws SQLException {
        return (dbc==null) ? dbc = new DBConnection() : dbc;
    }

    public Connection getConnection() {
        return connection;
    }
}
