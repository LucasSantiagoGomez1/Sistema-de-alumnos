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

@WebServlet("/editar-alumno")
public class EditarAlumnoServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String idTexto = request.getParameter("id");

        try {
            int id = Integer.parseInt(idTexto);

            AlumnoDAO alumnoDAO = new AlumnoDAO();
            Alumno alumno = alumnoDAO.buscarPorId(id);

            if (alumno == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "El alumno solicitado no existe"
                );
                return;
            }

            request.setAttribute("alumno", alumno);

            request.getRequestDispatcher("editarAlumno.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            throw new ServletException(
                    "El id recibido no es válido",
                    e
            );

        } catch (SQLException e) {
            throw new ServletException(
                    "No se pudo buscar el alumno",
                    e
            );
        }
    }
}