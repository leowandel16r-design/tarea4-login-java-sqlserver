package com.loginapp.dal;

import java.util.List;

/**
 * ABSTRACCION: contrato generico para operaciones CRUD, independiente
 * de la entidad concreta que se este manejando.
 */
public interface IRepositorio<T> {
    List<T> obtenerTodos();
    boolean agregar(T entidad);
    boolean actualizar(T entidad);
    boolean eliminar(int id);
}
