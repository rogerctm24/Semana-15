/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana.pkg15;

/**
 *
 * @author jordy
 */
import java.util.ArrayList;
public class Semana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // crear una lista
    ArrayList<Double>notas = new ArrayList<>();
    // agregar calificaciones
    notas.add(0.01);
    notas.add(10.01);
    System.out.println("calificaiones");
    for (int i = 0; i< notas.size (); i++){
    System.out.println("nota"+(i+1)+":"+notas.get(i));
    }
    }
    
}
