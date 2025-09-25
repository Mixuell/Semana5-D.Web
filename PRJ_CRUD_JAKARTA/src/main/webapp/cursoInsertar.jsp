<%@ page import="com.example.prj_crud_jakarta.model.entities.Administrador" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    HttpSession misesion = request.getSession();
    if (misesion.getAttribute("elAdministrador") == null) {
        response.sendRedirect("error.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nuevo Curso</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<jsp:include page="master.jsp"/>

<div class="container mt-4">
    <h2 class="mb-3">Insertar Curso</h2>
    <form action="cController" method="post">
        <input type="hidden" name="accion" value="insertar">

        <div class="form-group">
            <label>Código</label>
            <input type="text" name="txtCodigo" class="form-control" required>
        </div>

        <div class="form-group">
            <label>Nombre</label>
            <input type="text" name="txtNombre" class="form-control" required>
        </div>

        <div class="form-group">
            <label>Créditos</label>
            <input type="number" name="txtCreditos" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary">Guardar</button>
        <a href="cursoMan.jsp" class="btn btn-secondary">Cancelar</a>
    </form>
</div>
</body>
</html>


