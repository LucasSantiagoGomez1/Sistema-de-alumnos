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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Leer los parámetros como texto
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String edadTexto = request.getParameter("edad");
        String email = request.getParameter("email");
        String carrera = request.getParameter("carrera");

        // 2. Crear el mapa donde se guardarán todos los errores
        Map<String, String> errores = new HashMap<>();

        // 3. Validar campos obligatorios
        if (nombre == null || nombre.trim().isEmpty()) {
            errores.put("nombre", "El nombre es obligatorio");
        }

        if (apellido == null || apellido.trim().isEmpty()) {
            errores.put("apellido", "El apellido es obligatorio");
        }

        if (email == null || email.trim().isEmpty()) {
            errores.put("email", "El email es obligatorio");
        }

        if (carrera == null || carrera.trim().isEmpty()) {
            errores.put("carrera", "Debe seleccionar una carrera");
        }

        // 4. Validar y convertir la edad
        Integer edad = null;

        if (edadTexto == null || edadTexto.trim().isEmpty()) {
            errores.put("edad", "La edad es obligatoria");
        } else {
            try {
                edad = Integer.parseInt(edadTexto);

                if (edad < 16 || edad > 100) {
                    errores.put(
                            "edad",
                            "La edad debe estar entre 16 y 100 años"
                    );
                }

            } catch (NumberFormatException e) {
                errores.put(
                        "edad",
                        "La edad debe ser un número entero"
                );
            }
        }

        // 5. Si hay errores, volver al JSP sin guardar
        if (!errores.isEmpty()) {

            AlumnoDAO alumnoDAO = new AlumnoDAO();

            try {
                List<Alumno> alumnos = alumnoDAO.listar();
                request.setAttribute("alumnos", alumnos);

            } catch (SQLException e) {
                throw new ServletException(
                        "No se pudo cargar la lista de alumnos",
                        e
                );
            }

            request.setAttribute("errores", errores);

            // Conservar los valores que el usuario escribió
            request.setAttribute("nombre", nombre);
            request.setAttribute("apellido", apellido);
            request.setAttribute("edad", edadTexto);
            request.setAttribute("email", email);
            request.setAttribute("carrera", carrera);

            request.getRequestDispatcher("alumnos.jsp")
                    .forward(request, response);

            return;
        }

        // 6. Si todo es válido, crear el objeto Alumno
        Alumno alumno = new Alumno();

        alumno.setNombre(nombre.trim());
        alumno.setApellido(apellido.trim());
        alumno.setEdad(edad);
        alumno.setEmail(email.trim());
        alumno.setCarrera(carrera);

        // 7. Guardar en la base de datos
        AlumnoDAO alumnoDAO = new AlumnoDAO();

        try {
            alumnoDAO.guardar(alumno);

        } catch (SQLException e) {
            throw new ServletException(
                    "No se pudo guardar el alumno",
                    e
            );
        }

        // 8. Redirigir al listado para evitar repetir el POST
        response.sendRedirect(
                request.getContextPath()
                        + "/alumnos?mensaje=Alumno registrado correctamente"
        );
    }
}