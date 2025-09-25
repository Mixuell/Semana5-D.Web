<%@ page import="com.example.prj_crud_jakarta.model.entities.Administrador" %>
<%@ page import="com.example.prj_crud_jakarta.services.CursoService" %>
<%@ page import="com.example.prj_crud_jakarta.services.impl.CursoServiceImpl" %>
<%@ page import="com.example.prj_crud_jakarta.model.entities.Curso" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mantenimiento de Cursos</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp"/>

<%
    HttpSession misesion = request.getSession();
    if (misesion.getAttribute("elAdministrador") == null) {
        response.sendRedirect("error.jsp");
        return;
    }
    Administrador adm = (Administrador) misesion.getAttribute("elAdministrador");
    String nombre = adm.getNombres() + " " + adm.getApellidos();
    CursoService servicio = new CursoServiceImpl();
%>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h1 class="h3">Mantenimiento de Cursos</h1>
        <a href="cursoInsertar.jsp" class="btn btn-success">
            <i class="fa fa-plus"></i> Nuevo Curso
        </a>
    </div>

    <p><strong>Bienvenido:</strong> <%= nombre %></p>

    <table class="table table-striped table-bordered text-center">
        <thead class="thead-dark">
        <tr>
            <th>Código</th>
            <th>Nombre</th>
            <th>Créditos</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <% for (Curso curso : servicio.listar()) { %>
        <tr>
            <td><%= curso.getCodigo() %></td>
            <td><%= curso.getNombre() %></td>
            <td><%= curso.getCreditos() %></td>
            <td>
                <a class="btn btn-warning btn-sm" href="cursoActualizar.jsp?id=<%=curso.getCodigo()%>">
                    <i class="fa fa-pencil"></i> Actualizar
                </a>
                <a class="btn btn-danger btn-sm" href="cursoEliminar.jsp?id=<%=curso.getCodigo()%>">
                    <i class="fa fa-trash"></i> Eliminar
                </a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>


