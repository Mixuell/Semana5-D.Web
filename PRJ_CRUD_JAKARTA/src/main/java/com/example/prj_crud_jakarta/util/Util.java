package com.example.prj_crud_jakarta.util;

public class Util {

    // Si necesitas el enum Tipo, dejamos un valor por defecto
    public static Tipo opc = Tipo.CST;

    // Mensajes de error por defecto
    public static final String ERROR1 = "Error de conexión a la base de datos";
    public static final String ERROR2 = "Error en la operación SQL";

    // Ruta al archivo externo de configuración de la base de datos
    public static final String RUTA = "c:/config/Datos.ini";
}
