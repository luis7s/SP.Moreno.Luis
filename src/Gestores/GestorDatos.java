/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import Interfaces.Operacion;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Luis Moreno
 */
public class GestorDatos<T> implements Operacion<T>{
    private List<T> lista;
    public GestorDatos()
    {
        lista=new ArrayList<>();
    }

    @Override
    public void agregar(T obj) {
        lista.add(obj);
    }

    @Override
    public void eliminar(T obj) {
        lista.remove(obj);
    }

    @Override
    public List<T> listar() {
        return lista;
    }
    public void limpiar()
    {
        lista.clear();
    }
}
