package com.example.prj_crud_jakarta.model.daos.impl;

import com.example.prj_crud_jakarta.model.daos.CursoDao;
import com.example.prj_crud_jakarta.model.entities.Curso;
import com.example.prj_crud_jakarta.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoCallableStatement implements CursoDao {

    @Override
    public List<Curso> findAll() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "{call sp_find_all_curso()}";

        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql);
             ResultSet rs = cst.executeQuery()) {

            while (rs.next()) {
                cursos.add(new Curso(
                        rs.getString("chrCurCodigo"),
                        rs.getString("vchCurNombre"),
                        rs.getInt("intCurCreditos")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error en findAll: " + e.getMessage());
        }
        return cursos;
    }

    @Override
    public void create(Curso curso) {
        String sql = "{call sp_ins_curso(?,?,?)}";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, curso.getCodigo());
            cst.setString(2, curso.getNombre());
            cst.setInt(3, curso.getCreditos());
            cst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en create: " + e.getMessage());
        }
    }

    @Override
    public Curso find(String id) {
        Curso curso = null;
        String sql = "{call sp_find_curso(?)}";

        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, id);
            try (ResultSet rs = cst.executeQuery()) {
                if (rs.next()) {
                    curso = new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en find: " + e.getMessage());
        }
        return curso;
    }

    @Override
    public void update(Curso curso) {
        String sql = "{call sp_upd_curso(?,?,?)}";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, curso.getCodigo());
            cst.setString(2, curso.getNombre());
            cst.setInt(3, curso.getCreditos());
            cst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en update: " + e.getMessage());
        }
    }

    @Override
    public void delete(String id) {
        String sql = "{call sp_del_curso(?)}";
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(sql)) {

            cst.setString(1, id);
            cst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en delete: " + e.getMessage());
        }
    }

    @Override
    public List<Curso> findByRangeCreditos(int min, int max) {
        // Si no tienes SP, puedes crearlo o usar directamente SQL aquí
        return List.of();
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        // Igual que arriba, depende si tienes un SP para búsqueda
        return List.of();
    }
}
