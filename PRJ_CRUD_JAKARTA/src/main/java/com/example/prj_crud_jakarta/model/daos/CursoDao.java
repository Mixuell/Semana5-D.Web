package com.example.prj_crud_jakarta.model.daos;

import com.example.prj_crud_jakarta.model.entities.Curso;
import java.util.List;

public interface CursoDao {

    // Listar todos los cursos
    List<Curso> findAll();

    // Buscar curso por código
    Curso find(String id);

    // Crear curso
    void create(Curso curso);

    // Actualizar curso
    void update(Curso curso);

    // Eliminar curso
    void delete(String id);

    // Buscar cursos por rango de créditos
    List<Curso> findByRangeCreditos(int min, int max);

    // Buscar cursos por nombre (LIKE)
    List<Curso> findByNombre(String nombre);
}
