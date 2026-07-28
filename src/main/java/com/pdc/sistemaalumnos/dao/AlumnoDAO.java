package com.pdc.sistemaalumnos.dao;

import com.pdc.sistemaalumnos.model.Alumno;
import com.pdc.sistemaalumnos.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    public void guardar(Alumno alumno) throws SQLException {

        String sql = """
                INSERT INTO alumnos
                    (nombre, apellido, edad, email, carrera)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellido());
            ps.setInt(3, alumno.getEdad());
            ps.setString(4, alumno.getEmail());
            ps.setString(5, alumno.getCarrera());

            ps.executeUpdate();
        }
    }

    public List<Alumno> listar() throws SQLException {

        String sql = """
            SELECT id, nombre, apellido, edad, email, carrera
            FROM dbo.alumnos
            ORDER BY id
            """;

        List<Alumno> alumnos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet resultado = ps.executeQuery()) {

            while (resultado.next()) {

                Alumno alumno = new Alumno();

                alumno.setId(resultado.getInt("id"));
                alumno.setNombre(resultado.getString("nombre"));
                alumno.setApellido(resultado.getString("apellido"));
                alumno.setEdad(resultado.getInt("edad"));
                alumno.setEmail(resultado.getString("email"));
                alumno.setCarrera(resultado.getString("carrera"));

                alumnos.add(alumno);
            }
        }

        return alumnos;
    }

    public void eliminar(int id) throws SQLException {

        String sql = """
            DELETE FROM dbo.alumnos
            WHERE id = ?
            """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }

    public Alumno buscarPorId(int id) throws SQLException {

        String sql = """
            SELECT id, nombre, apellido, edad, email, carrera
            FROM dbo.alumnos
            WHERE id = ?
            """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet resultado = ps.executeQuery()) {

                if (resultado.next()) {

                    Alumno alumno = new Alumno();

                    alumno.setId(resultado.getInt("id"));
                    alumno.setNombre(resultado.getString("nombre"));
                    alumno.setApellido(resultado.getString("apellido"));
                    alumno.setEdad(resultado.getInt("edad"));
                    alumno.setEmail(resultado.getString("email"));
                    alumno.setCarrera(resultado.getString("carrera"));

                    return alumno;
                }
            }
        }

        return null;
    }

    public void actualizar(Alumno alumno) throws SQLException {

        String sql = """
            UPDATE dbo.alumnos
            SET nombre = ?,
                apellido = ?,
                edad = ?,
                email = ?,
                carrera = ?
            WHERE id = ?
            """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellido());
            ps.setInt(3, alumno.getEdad());
            ps.setString(4, alumno.getEmail());
            ps.setString(5, alumno.getCarrera());
            ps.setInt(6, alumno.getId());

            ps.executeUpdate();
        }
    }
}
