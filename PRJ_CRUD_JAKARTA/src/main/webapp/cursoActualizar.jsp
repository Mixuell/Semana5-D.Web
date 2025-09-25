<%@ page import="com.example.prj_crud_jakarta.model.entities.Administrador" %>
<%@ page import="com.example.prj_crud_jakarta.model.entities.Curso" %>
<%@ page import="com.example.prj_crud_jakarta.services.CursoService" %>
<%@ page import="com.example.prj_crud_jakarta.services.impl.CursoServiceImpl" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%
    HttpSession misesion = request.getSession();
    if (misesion.getAttribute("elAdministrador") == null) {
        response.sendRedirect("error.jsp");
        return;
    }
    String id = request.getParameter("id");
    CursoService servicio = new CursoServiceImpl();
    Curso curso = servicio.buscar(id);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Actualizar Curso</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<jsp:include page="master.jsp"/>
<div class="container mt-4">
    <h2>Actualizar curso</h2>
    <form action="cController" method="post">
        <input type="hidden" name="accion" value="actualizar">

        <div class="form-group">
            <label for="codigo">Código:</label>
            <input type="text" id="codigo" name="txtCodigo" value="<%= curso.getCodigo() %>" class="form-control" readonly>
        </div>

        <div class="form-group">
            <label for="nombre">Nombre:</label>
            <input type="text" id="nombre" name="txtNombre" value="<%= curso.getNombre() %>" class="form-control" required>
        </div>

        <div class="form-group">
            <label for="creditos">Créditos:</label>
            <input type="number" id="creditos" name="txtCreditos" value="<%= curso.getCreditos() %>" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary">Actualizar</button>
        <a href="cursoMan.jsp" class="btn btn-secondary">Cancelar</a>
    </form>
</div>
</body>
</html>


