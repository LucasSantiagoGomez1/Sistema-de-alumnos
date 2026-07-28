package com.pdc.sistemaalumnos.servlet;

import com.pdc.sistemaalumnos.dao.AlumnoDAO;
import com.pdc.sistemaalumnos.model.Alumno;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/actualizar-alumno")
public class ActualizarAlumnoServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            Alumno alumno = new Alumno();

            alumno.setId(
                    Integer.parseInt(request.getParameter("id"))
            );

            alumno.setNombre(
                    request.getParameter("nombre")
            );

            alumno.setApellido(
                    request.getParameter("apellido")
            );

            alumno.setEdad(
                    Integer.parseInt(request.getParameter("edad"))
            );

            alumno.setEmail(
                    request.getParameter("email")
            );

            alumno.setCarrera(
                    request.getParameter("carrera")
            );

            AlumnoDAO alumnoDAO = new AlumnoDAO();
            alumnoDAO.actualizar(alumno);

            response.sendRedirect(
                    request.getContextPath()
                            + "/alumnos?mensaje=Alumno actualizado correctamente"
            );

        } catch (NumberFormatException e) {
            throw new ServletException(
                    "El id o la edad no tienen un formato válido",
                    e
            );

        } catch (SQLException e) {
            throw new ServletException(
                    "No se pudo actualizar el alumno",
                    e
            );
        }
    }
}