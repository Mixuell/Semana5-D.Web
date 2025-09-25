package com.example.prj_crud_jakarta.model.daos.impl;

import com.example.prj_crud_jakarta.model.daos.CursoDao;
import com.example.prj_crud_jakarta.model.entities.Curso;
import com.example.prj_crud_jakarta.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoPreparedStatement implements CursoDao {

    @Override
    public List<Curso> findAll() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT chrCurCodigo, vchCurNombre, intCurCreditos FROM Curso";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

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
        String sql = "INSERT INTO Curso(chrCurCodigo, vchCurNombre, intCurCreditos) VALUES(?,?,?)";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, curso.getCodigo());
            ps.setString(2, curso.getNombre());
            ps.setInt(3, curso.getCreditos());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en create: " + e.getMessage());
        }
    }

    @Override
    public Curso find(String id) {
        Curso curso = null;
        String sql = "SELECT chrCurCodigo, vchCurNombre, intCurCreditos FROM Curso WHERE chrCurCodigo = ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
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
        String sql = "UPDATE Curso SET vchCurNombre=?, intCurCreditos=? WHERE chrCurCodigo=?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, curso.getNombre());
            ps.setInt(2, curso.getCreditos());
            ps.setString(3, curso.getCodigo());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en update: " + e.getMessage());
        }
    }

    @Override
    public void delete(String id) {
        String sql = "DELETE FROM Curso WHERE chrCurCodigo=?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error en delete: " + e.getMessage());
        }
    }

    @Override
    public List<Curso> findByRangeCreditos(int min, int max) {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT chrCurCodigo, vchCurNombre, intCurCreditos FROM Curso WHERE intCurCreditos BETWEEN ? AND ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, min);
            ps.setInt(2, max);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cursos.add(new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en findByRangeCreditos: " + e.getMessage());
        }
        return cursos;
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT chrCurCodigo, vchCurNombre, intCurCreditos FROM Curso WHERE vchCurNombre LIKE ?";

        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cursos.add(new Curso(
                            rs.getString("chrCurCodigo"),
                            rs.getString("vchCurNombre"),
                            rs.getInt("intCurCreditos")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en findByNombre: " + e.getMessage());
        }
        return cursos;
    }
}
