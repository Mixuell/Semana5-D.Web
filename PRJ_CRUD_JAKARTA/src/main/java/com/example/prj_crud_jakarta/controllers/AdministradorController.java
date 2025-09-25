package com.example.prj_crud_jakarta.controllers;

import com.example.prj_crud_jakarta.model.entities.Administrador;
import com.example.prj_crud_jakarta.services.AdministradorService;
import com.example.prj_crud_jakarta.services.impl.AdministradorServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "AdministradorController", urlPatterns = {"/sValidador", "/admin"})
public class AdministradorController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String sUsuario = request.getParameter("txtUsuario");
        String sPassword = request.getParameter("txtPassword");

        AdministradorService servicio = new AdministradorServiceImpl();

        Administrador adm = servicio.validar(sUsuario, sPassword);

        if (adm != null) {
            request.getSession().setAttribute("elAdministrador", adm);
            response.sendRedirect("principal.jsp");
        } else {
            response.sendRedirect("error.jsp");
        }
    }
}