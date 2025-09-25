<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Intranet</title>
    <!-- Bootstrap & FontAwesome -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>

<!-- ✅ Navbar con Bootstrap -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/principal.jsp">
        <i class="fa fa-home"></i> Intranet
    </a>
    <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav"
            aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav mr-auto">

            <!-- Inicio -->
            <li class="nav-item">
                <a class="nav-link" href="${pageContext.request.contextPath}/principal.jsp">
                    <i class="fa fa-home"></i> Inicio
                </a>
            </li>

            <!-- Gestión Cursos -->
            <li class="nav-item dropdown">
                <a class="nav-link dropdown-toggle" href="#" id="gestionCursosDropdown" role="button"
                   data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                    <i class="fa fa-book"></i> Gestión Cursos
                </a>
                <div class="dropdown-menu" aria-labelledby="gestionCursosDropdown">
                    <a class="dropdown-item" href="${pageContext.request.contextPath}/cursoMan.jsp">Cursos</a>
                    <a class="dropdown-item" href="#">Créditos</a>
                </div>
            </li>

            <!-- Gestión Docente -->
            <li class="nav-item dropdown">
                <a class="nav-link dropdown-toggle" href="#" id="gestionDocenteDropdown" role="button"
                   data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                    <i class="fa fa-chalkboard-teacher"></i> Gestión Docente
                </a>
                <div class="dropdown-menu" aria-labelledby="gestionDocenteDropdown">
                    <a class="dropdown-item" href="#">Profesores</a>
                    <a class="dropdown-item" href="#">Asignaciones</a>
                </div>
            </li>

            <!-- Gestión Alumnos -->
            <li class="nav-item dropdown">
                <a class="nav-link dropdown-toggle" href="#" id="gestionAlumnosDropdown" role="button"
                   data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                    <i class="fa fa-users"></i> Gestión Alumnos
                </a>
                <div class="dropdown-menu" aria-labelledby="gestionAlumnosDropdown">
                    <a class="dropdown-item" href="#">Listado</a>
                    <a class="dropdown-item" href="#">Notas</a>
                </div>
            </li>
        </ul>

        <!-- Buscador -->
        <form class="form-inline my-2 my-lg-0">
            <input class="form-control mr-sm-2" type="search" placeholder="Buscar" aria-label="Buscar">
            <button class="btn btn-outline-light my-2 my-sm-0" type="submit">
                <i class="fa fa-search"></i> Buscar
            </button>
        </form>
    </div>
</nav>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>

