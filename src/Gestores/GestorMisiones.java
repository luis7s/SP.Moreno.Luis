/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import Excepciones.MisionDuplicadaException;
import Excepciones.MisionNoEncontradaException;
import Excepciones.TipoMisionInvalidaException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import model.MisionEspacial;
import model.MisionNoTripulada;
import model.MisionTripulada;

/**
 *
 * @author Luis Moreno
 */
public class GestorMisiones {

    private GestorDatos<MisionEspacial> gestor;
    
    public GestorMisiones() {
        gestor = new GestorDatos<>();
    }
    
    public void agregarMision(MisionEspacial mision) throws MisionDuplicadaException {
        
        for (MisionEspacial m : gestor.listar()) {
            if (m.getIdMision() == mision.getIdMision()) {
                throw new MisionDuplicadaException("Ya existe mision con ese id");
            }
        }
        
        gestor.agregar(mision);
    }
    
    public List<MisionEspacial> listarMisiones() {
        return gestor.listar();
    }
    
    public void eliminarMision(int id) throws MisionNoEncontradaException {
        MisionEspacial m = buscarMision(id);
        gestor.eliminar(m);
    }
    
    public void modificarMision(int id, MisionEspacial nueva) throws MisionNoEncontradaException,TipoMisionInvalidaException
    {
        MisionEspacial actual = buscarMision(id);
        
        if(actual.getClass() != nueva.getClass())
        {
            throw new TipoMisionInvalidaException("El tipo de mision es invalido");
        }
        
        actual.setNombre(nueva.getNombre());
        actual.setDestino(nueva.getDestino());
        actual.setPresupuesto(nueva.getPresupuesto());
        actual.setDuracionEstimada(nueva.getDuracionEstimada());
        actual.setAgencia(nueva.getAgencia());
        
        if(actual instanceof MisionTripulada)
        {
            MisionTripulada original = (MisionTripulada) actual;
            MisionTripulada modificada = (MisionTripulada) nueva;
            
            original.setCantidadAstronautas(modificada.getCantidadAstronautas());
        }
        
        if(actual instanceof MisionNoTripulada)
        {
            MisionNoTripulada original = (MisionNoTripulada) actual;
            MisionNoTripulada modificada = (MisionNoTripulada) nueva;
            
            original.setTipo(modificada.getTipo());
        }
        
    }
    
    private MisionEspacial buscarMision(int id) throws MisionNoEncontradaException {
        for (MisionEspacial m : gestor.listar()) {
            if (m.getIdMision() == id) {
                return m;
            }
        }
        
        throw new MisionNoEncontradaException("No se encontro la mision");
    }
    
    public void guardarMisiones(String archivo) throws IOException
    {
        try(ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo)))
        {
            salida.writeObject(new ArrayList<>(gestor.listar()));
        }
    }
    
    public void cargarMisiones(String archivo) throws IOException
    {
        File f = new File(archivo);
        
        if(!f.exists())
        {
            return;
        }
        
        try(ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo)))
        {
            List<MisionEspacial> misiones = (List<MisionEspacial>) entrada.readObject();
            gestor.limpiar();
            for (MisionEspacial m : misiones) {
                gestor.agregar(m);
            }
        }catch(ClassNotFoundException e)
        {
            throw new IOException("Error ", e);
        }
    }
}
