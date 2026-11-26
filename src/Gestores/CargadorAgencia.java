/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestores;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.AgenciaEspacial;

/**
 *
 * @author Luis Moreno
 */
public class CargadorAgencia {
    public List<AgenciaEspacial> cargarAgencias(String archivo) throws IOException
    {
        List<AgenciaEspacial> agencias = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            br.readLine();
            
            while((linea = br.readLine()) != null)
            {
                AgenciaEspacial agencia = AgenciaEspacial.fromCsv(linea);
                agencias.add(agencia);
            }
        }
        
        return agencias;
        
        
        
    }
}
