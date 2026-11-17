package org.openjfx.re.unida;
import jdk.swing.interop.SwingInterOpUtils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/reunida_db";
    private static final String USER = "postgres";
    private static final String PASS = "12345";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    //Metodo para probar que la conexión funciona
    public static void main(String[] args) {
        try (Connection conn = conectar()){
            System.out.println("Conexión exitosa a PostgreSQL");
        } catch (SQLException e){
            System.out.println("Error al conectar: "+e.getMessage());
        }
    }
}
