/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Luis Moreno
 */
public class MisionTripulada extends MisionEspacial {
    
    private int cantidadAstronautas;
    
    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, AgenciaEspacial agencia, int cantidadAstronautas) {
        super(idMision, nombre, destino, presupuesto, duracionEstimada, agencia);
        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }

    public void setCantidadAstronautas(int cantidadAstronautas) {
        this.cantidadAstronautas = cantidadAstronautas;
    }

    @Override
    public String toString() {
        
        return super.toString() + " cantidadAstronautas= " + cantidadAstronautas + '}';
    }

 
    
}
