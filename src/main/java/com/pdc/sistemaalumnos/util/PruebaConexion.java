package com.pdc.sistemaalumnos.util;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            System.out.println("Conexión exitosa con SQL Server");

        } catch (SQLException e) {

            System.out.println("Error al conectar con SQL Server");
            e.printStackTrace();

        }
    }
}