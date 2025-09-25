package com.example.prj_crud_jakarta.model.daos;

import com.example.prj_crud_jakarta.model.entities.Administrador;

public interface AdministradorDao {
    public Administrador validar(String user, String password);
}
