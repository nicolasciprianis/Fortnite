package Asociacion;

public class Escuadron {
    private Jugador[] jugadores;
    private int contador;

    public Escuadron() {
        this.jugadores = new Jugador[4];
        this.contador = 0;
    }

    public void agregarJugador(Jugador jugador) {
        if(contador < jugadores.length) {
            jugadores[contador] = jugador;
            contador++;
        }else{
            System.out.println("El escuadron esta lleno ");
        }
    }

    public void mostrarJugadores() {
        for (int i = 0; i < jugadores.length; i++) {
            System.out.println("Nombre: " + jugadores[i].getNombre() + "\t Nivel: " + jugadores[i].getNivel());
        }
    }
}
