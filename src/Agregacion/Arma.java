package Agregacion;

public class Arma {
    private String nombre;
    private String calidad;

    public Arma(String nombre, String calidad) {
        this.nombre = nombre;
        this.calidad = calidad;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCalidad() {
        return calidad;
    }
}
