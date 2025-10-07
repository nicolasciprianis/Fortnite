import Agregacion.Arma;
import Agregacion.Inventario;
import Asociacion.Escuadron;
import Asociacion.Jugador;
import Composicion.Mapa;
import Dependencia.Objeto;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ASOCIACION ===");
        Jugador j1 = new Jugador("Sio     " , 20);
        Jugador j2 = new Jugador("Morrissj2" , 0);
        Jugador j3 = new Jugador("Valemomos" , 14);
        Jugador j4 = new Jugador("Rekvle  " , 32);
        Jugador j5 = new Jugador("Sora" , 45);

        Escuadron squad = new Escuadron();
        squad.agregarJugador(j1);
        squad.agregarJugador(j2);
        squad.agregarJugador(j3);
        squad.agregarJugador(j4);
        squad.agregarJugador(j5);
        System.out.println("\nESCUADRON:");
        squad.mostrarJugadores();


        System.out.println("\n=== AGREGACION ===");
        Arma arma1 = new Arma("Sniper" , "Epica");
        Arma arma2 = new Arma("Rifle" , "Legendaria");
        Arma arma3 = new Arma("Escopeta" , "Mitica");

        Inventario inventario = new Inventario(2);
        inventario.agregarArma(arma1);
        inventario.agregarArma(arma2);
        inventario.agregarArma(arma3);

        inventario.mostrarInventario();
        System.out.println("Arma fuera del inventario: " + arma3.getNombre());


        System.out.println("\n=== COMPOSICION ===");
        Mapa mapa = new Mapa(4);
        mapa.crearZona(200 , "Montañas");
        mapa.crearZona(500 , "Pradera");
        mapa.crearZona(330 , "Ciudad");
        mapa.crearZona(450 , "Playa");

        mapa.mostrarMapa();

        System.out.println("\n=== DEPENDENCIA ===");
        System.out.println();

        Objeto botiquin = new Objeto("Botiquin", 50 , "salud");
        Objeto minishield = new Objeto("Mini Shield", 25 , "escudo");

        j3.mostrarEstado();
        System.out.println();
        j3.usarObjeto(botiquin);
        j3.usarObjeto(minishield);
        System.out.println();
        j3.mostrarEstado();
    }
}