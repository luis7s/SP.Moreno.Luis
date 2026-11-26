/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Luis Moreno
 */
public class MisionNoTripulada extends MisionEspacial{
    
    private TipoDispositivo tipo;
    
    public MisionNoTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, AgenciaEspacial agencia, TipoDispositivo tipo) {
        super(idMision, nombre, destino, presupuesto, duracionEstimada, agencia);
        this.tipo = tipo;
    }

    public TipoDispositivo getTipo() {
        return tipo;
    }

    public void setTipo(TipoDispositivo tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return super.toString() + " tipo = " + tipo;
    }
    
}
