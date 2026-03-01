package com.mycompany.ecoreserva;

import com.mycompany.ecoreserva.IVacunable;

/**
 * @author natha
 * @version 1.0
 * @created 25-Feb-2026 12:00:34 PM
 */
public class Mamifero extends Animal implements IVacunable {

    private int edad;
    private String nombre;


    public Mamifero(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

	

    @Override
    public void alimentar(){
    System.out.println("Se alimento " + this.nombre + " el Mamifero");
    }

    /**
     * 
     * @param tipoVacuna
     * @return 
     */
    @Override
    public String aplicarVacuna(String tipoVacuna){
            return ("se vacuno" + this.nombre + "contra" + tipoVacuna);
    }

    @Override
    public void emitirSonido(){
        System.out.println("wouf wouf");

    }

}