<%--
  Created by IntelliJ IDEA.
  User: usuario
  Date: 12/7/2026
  Time: 21:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <title>Sistema de Registro de Alumnos</title>
    <link rel="stylesheet" href="css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th,
        td {
            border: 1px solid #cccccc;
            padding: 10px;
            text-align: left;
        }

        th {
            background-color: #f2f2f2;
        }
    </style>
</head>

<body>

<section>
    <h1 class="mb-5">Sistema de Gestion de Alumnos</h1>


    <h2>Registrar Alumno</h2>

    <c:if test="${not empty param.mensaje}">
        <div class="alert alert-success alert-dismissible fade show"
             role="alert">

            <c:out value="${param.mensaje}"/>

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Cerrar">
            </button>
        </div>
    </c:if>

    <!-- Formulario -->
    <form id="formRegistro"
          action="${pageContext.request.contextPath}/registro"
          method="post"
          class="border border-2 rounded-4 p-4 bg-light shadow-sm"
          novalidate>

            <!-- Fila: Nombre y Apellido -->
            <div class="row g-4 mb-3">
                <div class="col-md-6">
                    <label for="inputName" class="form-label fw-semibold">Nombre</label>
                    <input type="text"
                           class="form-control"
                           id="inputName"
                           name="nombre"
                           placeholder="Ej: Juan"
                           value="<c:out value='${nombre}'/>">

                    <c:if test="${not empty errores.nombre}">
                        <small class="text-danger">
                            <c:out value="${errores.nombre}"/>
                        </small>
                    </c:if>
                </div>
                <div class="col-md-6">
                    <label for="inputLastName" class="form-label fw-semibold">Apellido</label>
                    <input type="text"
                           class="form-control"
                           id="inputLastName"
                           name="apellido"
                           placeholder="Ej: Pérez"
                           value="<c:out value='${apellido}'/>">

                    <c:if test="${not empty errores.apellido}">
                        <small class="text-danger">
                            <c:out value="${errores.apellido}"/>
                        </small>
                    </c:if>
                </div>
            </div>

            <!-- Fila: Edad y Email -->
            <div class="row g-4 mb-3">
                <div class="col-md-6">
                    <label for="inputAge" class="form-label fw-semibold">Edad</label>
                    <input type="text"
                           class="form-control"
                           id="inputAge"
                           name="edad"
                           placeholder="Ej: 25"
                           value="<c:out value='${edad}'/>">

                    <c:if test="${not empty errores.edad}">
                        <small class="text-danger">
                            <c:out value="${errores.edad}"/>
                        </small>
                    </c:if>
                </div>
                <div class="col-md-6">
                    <label for="inputEmail" class="form-label fw-semibold">Email</label>
                    <input type="text"
                           class="form-control"
                           id="inputEmail"
                           name="email"
                           placeholder="ejemplo@correo.com"
                           value="<c:out value='${email}'/>">

                    <c:if test="${not empty errores.email}">
                        <small class="text-danger">
                            <c:out value="${errores.email}"/>
                        </small>
                    </c:if>
                </div>
            </div>

            <!-- Fila: Carrera (select) -->
            <div class="row g-4 mb-4">
                <div class="col-12">
                    <label for="inputCareer" class="form-label fw-semibold">Carrera</label>
                    <select class="form-select"
                            id="inputCareer"
                            name="carrera">

                        <option value=""
                                <c:if test="${empty carrera}">selected</c:if>>
                            Selecciona una carrera
                        </option>

                        <option value="informatica"
                                <c:if test="${carrera == 'informatica'}">selected</c:if>>
                            Ingeniería Informática
                        </option>

                        <option value="administracion"
                                <c:if test="${carrera == 'administracion'}">selected</c:if>>
                            Administración de Empresas
                        </option>

                        <option value="diseño"
                                <c:if test="${carrera == 'diseño'}">selected</c:if>>
                            Diseño Gráfico
                        </option>

                        <option value="medicina"
                                <c:if test="${carrera == 'medicina'}">selected</c:if>>
                            Medicina
                        </option>

                    </select>

                    <c:if test="${not empty errores.carrera}">
                        <small class="text-danger">
                            <c:out value="${errores.carrera}"/>
                        </small>
                    </c:if>
                </div>
            </div>

        <button type="submit" class="btn btn-primary px-5 py-2 fw-semibold">
            Registrar alumno
        </button>
    </form>
</section>

<hr>

<section>
    <h2>Listado de alumnos</h2>

    <c:choose>

        <c:when test="${empty alumnos}">
            <p>No hay alumnos registrados.</p>
        </c:when>

        <c:otherwise>

            <table class="table table-striped table-hover">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Apellido</th>
                    <th>Edad</th>
                    <th>Email</th>
                    <th>Carrera</th>
                    <th>Acciones</th>
                </tr>
                </thead>

                <tbody>

                <c:forEach items="${alumnos}" var="alumno">
                    <tr>
                        <td><c:out value="${alumno.id}"/></td>
                        <td><c:out value="${alumno.nombre}"/></td>
                        <td><c:out value="${alumno.apellido}"/></td>
                        <td><c:out value="${alumno.edad}"/></td>
                        <td><c:out value="${alumno.email}"/></td>
                        <td><c:out value="${alumno.carrera}"/></td>
                        <td>

                            <a href="${pageContext.request.contextPath}/editar-alumno?id=${alumno.id}" class="btn btn-warning btn-sm">
                                Editar
                            </a>

                            <form action="${pageContext.request.contextPath}/eliminar-alumno"
                                  method="post"
                                  class="d-inline"
                                  onsubmit="return confirm('¿Está seguro de que desea eliminar este alumno?');">

                                <input type="hidden"
                                       name="id"
                                       value="${alumno.id}">

                                <button type="submit"
                                        class="btn btn-danger btn-sm">
                                    Eliminar
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>

                </tbody>
            </table>

        </c:otherwise>

    </c:choose>
</section>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<!-- <script src="${pageContext.request.contextPath}/js/app.js"></script> -->
</body>