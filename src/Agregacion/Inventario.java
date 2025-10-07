package Agregacion;

public class Inventario {
    private Arma[] armas;
    private int contador;

    public Inventario( int capacidad) {
        armas = new Arma[capacidad];
        contador = 0;
    }

    public void agregarArma(Arma arma) {
        if (contador < armas.length) {
            armas[contador] = arma;
            contador++;
        }else{
            System.out.println("Inventario lleno");
        }
    }

    public void mostrarInventario() {
        System.out.println("\nInventario:");
        for (Arma arma : armas) {
            System.out.println("Nombre del arma: " +arma.getNombre() + "\t\tCalidad: " + arma.getCalidad() );
        }
    }

}
