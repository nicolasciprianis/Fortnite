package Composicion;

public class Mapa {
    private ZonaSegura[] zonas;
    private int contador;

    public Mapa( int cantidadZonas) {
        this.zonas = new ZonaSegura[cantidadZonas];
        this.contador = 0;
    }

    public void crearZona(int radio, String ubicacion) {
        if (contador < zonas.length) {
            zonas[contador] = new ZonaSegura(radio, ubicacion);
            contador++;
        } else {
            System.out.println("Capacidad de zonas maximas ");
        }
    }

    public void mostrarMapa() {
        System.out.println("Mapa: ");
        System.out.println();
        for (int i = 0; i < contador; i++) {
            System.out.println("Zona " + (i+ 1) + "\nRadio: " + zonas[i].getRadio() + "\tUbicacion: " + zonas[i].getUbicacion());
        }
    }
}
