/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaces;

import java.util.List;

/**
 *
 * @author Luis Moreno
 */
public interface Operacion <T> {
    void agregar(T obj);
    void eliminar(T obj);
    List<T> listar();
}
