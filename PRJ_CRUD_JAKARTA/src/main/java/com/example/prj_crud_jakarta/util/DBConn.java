package com.example.prj_crud_jakarta.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.PropertyResourceBundle;

public class DBConn {
    private static String driver = null;
    private static String usuario = null;
    private static String password = null;
    private static String url = null;
    static PropertyResourceBundle properties;

    static {
        try {
            // Leer archivo externo: C:/config/Datos.ini
            properties = new PropertyResourceBundle(new FileInputStream(Util.RUTA));

            url = properties.getString("url");
            driver = properties.getString("driver");
            usuario = properties.getString("usuario");
            password = properties.getString("password");

            // Cargar el driver JDBC
            Class.forName(driver);

        } catch (IOException e) {
            System.out.println("⚠️ Error leyendo archivo de configuración: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("⚠️ Error cargando driver JDBC: " + e.getMessage());
        }
    }

    // Método para obtener conexión a la BD
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, usuario, password);
    }
}
