package Dependencia;

public class Objeto {
    private String nombre;
    private int cantidad;
    private String tipo;

    public Objeto(String nombre, int cantidad, String tipo) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.tipo = tipo.toLowerCase();
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getTipo() {
        return tipo;
    }
}
