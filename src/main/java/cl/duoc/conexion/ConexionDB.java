package cl.duoc.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:oracle:thin:@unidad3_high?TNS_ADMIN=C:/Wallet_AMStore";
    private static final String USER = "ADMIN";
    private static final String PASSWORD = "Apex.Duoc.2026";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}