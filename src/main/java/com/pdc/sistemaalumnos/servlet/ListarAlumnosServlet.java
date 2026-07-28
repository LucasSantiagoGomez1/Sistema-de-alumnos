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
import java.util.List;

@WebServlet("/alumnos")
public class ListarAlumnosServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        AlumnoDAO alumnoDAO = new AlumnoDAO();

        try {
            List<Alumno> alumnos = alumnoDAO.listar();

            request.setAttribute("alumnos", alumnos);

            request.getRequestDispatcher("alumnos.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "No se pudieron listar los alumnos",
                    e
            );
        }
    }
}