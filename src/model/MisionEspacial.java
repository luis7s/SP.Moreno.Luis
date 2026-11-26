/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Luis Moreno
 */
public abstract class MisionEspacial implements Serializable{
    private int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionEstimada;
    private AgenciaEspacial agencia;

    public MisionEspacial(int idMision, String nombre, String destino, double presupuesto, int duracionEstimada, AgenciaEspacial agencia) {
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionEstimada = duracionEstimada;
        this.agencia = agencia;
    }

    public int getIdMision() {
        return idMision;
    }

    public void setIdMision(int idMision) {
        this.idMision = idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public int getDuracionEstimada() {
        return duracionEstimada;
    }

    public void setDuracionEstimada(int duracionEstimada) {
        this.duracionEstimada = duracionEstimada;
    }

    public AgenciaEspacial getAgencia() {
        return agencia;
    }

    public void setAgencia(AgenciaEspacial agencia) {
        this.agencia = agencia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MisionEspacial{");
        sb.append("idMision=").append(idMision);
        sb.append(", nombre=").append(nombre);
        sb.append(", destino=").append(destino);
        sb.append(", presupuesto=").append(presupuesto);
        sb.append(", duracionEstimada=").append(duracionEstimada);
        sb.append(", agencia=").append(agencia);
        sb.append('}');
        return sb.toString();
    }
    
    
}
