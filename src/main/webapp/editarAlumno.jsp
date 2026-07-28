<%--
  Created by IntelliJ IDEA.
  User: usuario
  Date: 13/7/2026
  Time: 10:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <title>Editar alumno</title>
</head>

<body>

<h1>Editar alumno</h1>

<form action="${pageContext.request.contextPath}/actualizar-alumno"
      method="post">

    <input type="hidden"
           name="id"
           value="${alumno.id}">

    <div>
        <label for="nombre">Nombre:</label>

        <input type="text"
               id="nombre"
               name="nombre"
               value="${alumno.nombre}"
               required>
    </div>

    <div>
        <label for="apellido">Apellido:</label>

        <input type="text"
               id="apellido"
               name="apellido"
               value="${alumno.apellido}"
               required>
    </div>

    <div>
        <label for="edad">Edad:</label>

        <input type="number"
               id="edad"
               name="edad"
               value="${alumno.edad}"
               required>
    </div>

    <div>
        <label for="email">Email:</label>

        <input type="email"
               id="email"
               name="email"
               value="${alumno.email}"
               required>
    </div>

    <div>
        <label for="carrera">Carrera:</label>

        <input type="text"
               id="carrera"
               name="carrera"
               value="${alumno.carrera}"
               required>
    </div>

    <button type="submit">
        Guardar cambios
    </button>

</form>

</body>
</html>