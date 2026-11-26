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
public class AgenciaEspacial  implements Serializable{
    private int id;
    private String nombre;
    private String pais;
    private int anioFundacion;
    private String email;

    public AgenciaEspacial(int id, String nombre, String pais, int anioFundacion, String email) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.anioFundacion = anioFundacion;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public String getEmail() {
        return email;
    }
    
    public String toCsv()
    {
        return this.id +","+ this.nombre +"," + this.pais + "," +this.anioFundacion +"," + this.email; 
    }
    
    public static AgenciaEspacial fromCsv(String linea)
    {
        String[] datos = linea.split(",");
        int id = Integer.parseInt(datos[0]);
        String nombre = datos[1];
        String pais = datos[2];
        int anio = Integer.parseInt(datos[3]);
        String email = datos[4];
        
        return new AgenciaEspacial(id,nombre,pais,anio,email);
        
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AgenciaEspacial{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", pais=").append(pais);
        sb.append(", anioFundacion=").append(anioFundacion);
        sb.append(", email=").append(email);
        sb.append('}');
        return sb.toString();
    }
    
    
}
