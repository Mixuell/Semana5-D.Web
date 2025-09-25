package com.example.prj_crud_jakarta.model.daos.impl;

import com.example.prj_crud_jakarta.model.daos.AdministradorDao;
import com.example.prj_crud_jakarta.model.entities.Administrador;
import com.example.prj_crud_jakarta.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDaoCallableStatement implements AdministradorDao {

    @Override
    public Administrador validar(String user, String password) {
        Administrador administrador = null;

        String sql = "{call sp_login(?,?)}";

        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, user);
            cst.setString(2, password);

            try (ResultSet rs = cst.executeQuery()) {
                if (rs.next()) {
                    administrador = new Administrador();
                    administrador.setCodigo(rs.getString(1));
                    administrador.setLogin(rs.getString(2));
                    administrador.setPassword(rs.getString(3));
                    administrador.setNombres(rs.getString(4));
                    administrador.setApellidos(rs.getString(5));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error en validar: " + e.getMessage());
        }

        return administrador;
    }
}

