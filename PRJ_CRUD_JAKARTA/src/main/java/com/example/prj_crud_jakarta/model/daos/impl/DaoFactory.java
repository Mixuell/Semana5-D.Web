package com.example.prj_crud_jakarta.model.daos.impl;

import com.example.prj_crud_jakarta.model.daos.AdministradorDao;
import com.example.prj_crud_jakarta.model.daos.CursoDao;
import com.example.prj_crud_jakarta.util.Tipo;

public class DaoFactory {

    public static AdministradorDao getAdministradorDao(Tipo tipo) {
        switch (tipo) {
            case MEM:
                return new AdministradorDaoMemory();
            case PST:
                return new AdministradorDaoPreparedStatement();
            case CST:
                return new AdministradorDaoCallableStatement();
            default:
                return null;
        }
    }

    public static CursoDao getCursoDao(Tipo tipo) {
        switch (tipo) {
            case MEM:
                return new CursoDaoMemory();
            case PST:
                return new CursoDaoPreparedStatement();
            case CST:
                return new CursoDaoCallableStatement(); // ✅ Corregido
            default:
                return null;
        }
    }
}
