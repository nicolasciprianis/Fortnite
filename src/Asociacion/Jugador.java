package Asociacion;

import Dependencia.Objeto;

public class Jugador {
    private String nombre;
    private int nivel;
    private int salud;
    private int escudo;

    public Jugador(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.salud = 100;
        this.escudo = 0;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void usarObjeto(Objeto objeto) {
        if (objeto.getTipo().equals("salud")) {
            salud += objeto.getCantidad();
            if (salud > 100) salud = 100;
            System.out.println(nombre + " usó " + objeto.getNombre() +
                    " y recuperó " + objeto.getCantidad() + " de salud. Salud actual: " + salud);
        } else if (objeto.getTipo().equals("escudo")) {
            escudo += objeto.getCantidad();
            if (escudo > 100) escudo = 100;
            System.out.println(nombre + " usó " + objeto.getNombre() +
                    " y recuperó " + objeto.getCantidad() + " de escudo. Escudo actual: " + escudo);
        } else {
            System.out.println("El objeto " + objeto.getNombre() + " no es válido.");
        }
    }

    public void mostrarEstado() {
        System.out.println("Jugador: " + nombre + " | Salud: " + salud + " | Escudo: " + escudo);
    }
}
