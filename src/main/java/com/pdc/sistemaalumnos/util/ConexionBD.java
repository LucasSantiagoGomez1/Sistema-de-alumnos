package com.pdc.sistemaalumnos.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:sqlserver://localhost\\SQLEXPRESS;"
                    + "databaseName=SistemaAlumnos;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";

    private static final String USER = "usuario_alumnos";
    private static final String PASSWORD = "Alumno2026!";

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Tomcat no encontró el JAR del driver JDBC",
                    e
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}