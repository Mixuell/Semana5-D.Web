package com.example.prj_crud_jakarta.controllers;

import com.example.prj_crud_jakarta.model.entities.Curso;
import com.example.prj_crud_jakarta.services.CursoService;
import com.example.prj_crud_jakarta.services.impl.CursoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "CursoController", urlPatterns = {"/cController"})
public class CursoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        CursoService servicio = new CursoServiceImpl();

        if (accion == null) {
            response.sendRedirect("cursoMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                Curso cursoNuevo = new Curso(
                        request.getParameter("txtCodigo"),
                        request.getParameter("txtNombre"),
                        Integer.parseInt(request.getParameter("txtCreditos"))
                );
                servicio.grabar(cursoNuevo);
                break;

            case "actualizar":
                Curso cursoUpd = new Curso(
                        request.getParameter("txtCodigo"),
                        request.getParameter("txtNombre"),
                        Integer.parseInt(request.getParameter("txtCreditos"))
                );
                servicio.actualizar(cursoUpd);
                break;

            case "eliminar":
                String id = request.getParameter("txtCodigo");
                servicio.borrar(id);
                break;
        }

        response.sendRedirect("cursoMan.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Reusar la lógica de doGet
        doGet(request, response);
    }
}

