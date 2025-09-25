package com.example.prj_crud_jakarta.services.impl;

import com.example.prj_crud_jakarta.model.daos.CursoDao;
import com.example.prj_crud_jakarta.model.daos.impl.DaoFactory;
import com.example.prj_crud_jakarta.model.entities.Curso;
import com.example.prj_crud_jakarta.services.CursoService;
import com.example.prj_crud_jakarta.util.Util;

import java.util.List;

public class CursoServiceImpl implements CursoService {

    private CursoDao dao;

    public CursoServiceImpl() {
        dao = DaoFactory.getCursoDao(Util.opc); // Usa la fábrica
    }

    @Override
    public void grabar(Curso curso) {
        dao.create(curso);
    }

    @Override
    public Curso buscar(String id) {
        return dao.find(id);
    }

    @Override
    public List<Curso> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(Curso curso) {
        dao.update(curso);
    }

    @Override
    public void borrar(String id) {
        dao.delete(id);
    }

    @Override
    public List<Curso> filterByCreditos(int min, int max) {
        return dao.findByRangeCreditos(min, max);
    }
}
