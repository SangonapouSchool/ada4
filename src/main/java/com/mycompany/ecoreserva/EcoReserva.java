/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecoreserva;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author natha
 */
public class EcoReserva {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Mamifero(5,"alfredo"));
        animales.add(new Ave(2,"bob"));
        animales.add(new Mamifero(1,"Tommy"));
        animales.add(new Ave(6,"gertrude"));
        
        for (Animal a : animales) {
            a.alimentar();      
            a.emitirSonido();   
            System.out.println("-----");
        }
    
    }
    
}