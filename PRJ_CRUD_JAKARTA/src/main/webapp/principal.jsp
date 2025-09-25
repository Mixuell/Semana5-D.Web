<%--
  Created by IntelliJ IDEA.
  User: MIGUEL
  Date: 18/09/2025
  Time: 13:57
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="com.example.prj_crud_jakarta.model.entities.Administrador" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("elAdministrador")==null){
        response.sendRedirect("error.jsp");
    }else{
        Administrador adm = (Administrador)misesion.getAttribute("elAdministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Intranet</title>
</head>
<body>
<jsp:include page="master.jsp" />

<h2><a href="cursoMan.jsp">Mantenimiento de cursos</a> </h2>

</body>
<% } %>
</html>




