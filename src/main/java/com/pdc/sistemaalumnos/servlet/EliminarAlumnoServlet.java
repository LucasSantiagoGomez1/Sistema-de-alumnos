package com.pdc.sistemaalumnos.servlet;

import com.pdc.sistemaalumnos.dao.AlumnoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/eliminar-alumno")
public class EliminarAlumnoServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String idTexto = request.getParameter("id");

        try {
            int id = Integer.parseInt(idTexto);

            AlumnoDAO alumnoDAO = new AlumnoDAO();
            alumnoDAO.eliminar(id);

            response.sendRedirect(
                    request.getContextPath()
                            + "/alumnos?mensaje=Alumno eliminado correctamente"
            );

        } catch (NumberFormatException e) {
            throw new ServletException(
                    "El id recibido no es válido",
                    e
            );

        } catch (SQLException e) {
            throw new ServletException(
                    "No se pudo eliminar el alumno",
                    e
            );
        }
    }
}