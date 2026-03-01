package com.mycompany.ecoreserva;

/**
 * @author natha
 * @version 1.0
 * @created 25-Feb-2026 12:00:31 PM
 */
public class Ave extends Animal {

	private int edad;

    public Ave(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }
	private String nombre;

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

	public Ave(){

	}

	
        @Override
	public void alimentar(){
            System.out.println("Se alimento " + this.nombre + " el Ave");

	}

        @Override
	public void emitirSonido(){

            System.out.println("qwack qwack");
	}

}