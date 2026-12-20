package ahorcado;

import java.util.Random;
import java.util.Scanner;

public class Main { 

    static String[] palabras = {
            "programacion", "java", "ordenador", "teclado",
            "software", "calidad", "medicion", "repositorio"
        };

    static final int VICTORIAS_NECESARIAS = 3;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("1. Jugar contra el sistema");
        System.out.println("2. Competición entre dos jugadores");
        System.out.print("Elige modo: ");
        String modo = teclado.nextLine();

        if (modo.equals("1")) {
            jugarContraSistema(teclado);
        } else if (modo.equals("2")) {
            jugarCompeticion(teclado);
        } else {
            System.out.println("Modo no válido.");
        }
    }

    static void jugarContraSistema(Scanner teclado) {
        Random aleatorio = new Random();
        int posicion = aleatorio.nextInt(palabras.length);
        String elegida = palabras[posicion];

        jugarPartida(teclado, new Juego(elegida));
    }

    static void jugarCompeticion(Scanner teclado) {
        int victorias1 = 0;
        int victorias2 = 0;
        int partida = 1;

        while (victorias1 < VICTORIAS_NECESARIAS && victorias2 < VICTORIAS_NECESARIAS) {
            int proponente;
            int adivinador;
            if (partida % 2 == 1) {
                proponente = 1;
                adivinador = 2;
            } else {
                proponente = 2;
                adivinador = 1;
            }

            System.out.println("=== Partida " + partida + " ===");
            String secreta = pedirPalabraSecreta(teclado, proponente, adivinador);
            ocultarPantalla();

            System.out.println("Jugador " + adivinador + ", te toca adivinar.");
            boolean adivinada = jugarPartida(teclado, new Juego(secreta));

            int ganador;
            if (adivinada) {
                ganador = adivinador;
            } else {
                ganador = proponente;
            }

            if (ganador == 1) {
                victorias1++;
            } else {
                victorias2++;
            }

            System.out.println("Partida " + partida + ": punto para el jugador " + ganador + ".");
            System.out.println("Marcador: Jugador 1 = " + victorias1 + " | Jugador 2 = " + victorias2);
            partida++;
        }

        if (victorias1 > victorias2) {
            System.out.println("¡Gana la competición el jugador 1!");
        } else {
            System.out.println("¡Gana la competición el jugador 2!");
        }
    }

    static String pedirPalabraSecreta(Scanner teclado, int proponente, int adivinador) {
        System.out.println("Jugador " + proponente + ": escribe la palabra secreta (el jugador "
                + adivinador + " no debe mirar).");
        String palabra = teclado.nextLine().trim();
        while (!esPalabraValida(palabra)) {
            System.out.println("Solo se permiten letras. Prueba otra vez:");
            palabra = teclado.nextLine().trim();
        }
        return palabra;
    }

    static boolean esPalabraValida(String palabra) {
        if (palabra.length() == 0) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            if (!Character.isLetter(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    static void ocultarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    static boolean jugarPartida(Scanner teclado, Juego juego) {
        while (!juego.haTerminado()) {
            System.out.println(Dibujo.dibujar(juego.getFallos()));
            System.out.println(juego.getPalabraOculta());
            System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
            System.out.print("Letra: ");
            String entrada = teclado.nextLine();

            if (entrada.length() != 1) {
                System.out.println("Introduce una sola letra.");
            } else if (juego.yaUsada(entrada.charAt(0))) {
                System.out.println("Ya habías probado esa letra. No cuenta como fallo.");
            } else if (juego.introducirLetra(entrada.charAt(0))) {
                System.out.println("La letra está.");
            } else {
                System.out.println("Esa letra no está.");
            }
        }

        System.out.println(Dibujo.dibujar(juego.getFallos()));
        if (juego.getFallos() >= Juego.MAX_FALLOS) {
            System.out.println("Has perdido. La palabra era: " + juego.getPalabra());
            return false;
        } else {
            System.out.println("¡Has ganado! La palabra era: " + juego.getPalabra());
            return true;
        }
    }
}
