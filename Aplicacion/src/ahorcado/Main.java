package ahorcado;

import java.util.Random;
import java.util.Scanner;

public class Main {

    static String[] palabras = {
            "programacion", "java", "ordenador", "teclado",
            "software", "calidad", "medicion", "repositorio"
        };

    public static void main(String[] args) {

        Random aleatorio = new Random();
        int posicion = aleatorio.nextInt(palabras.length);
        String elegida = palabras[posicion];

        Juego juego = new Juego(elegida);
        Scanner teclado = new Scanner(System.in);

        while (juego.getPalabraOculta().contains("_") && juego.getFallos() < Juego.MAX_FALLOS) {
            System.out.println(Dibujo.dibujar(juego.getFallos()));
            System.out.println(juego.getPalabraOculta());
            System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
            System.out.print("Letra: ");
            String entrada = teclado.nextLine();

            if (entrada.length() != 1) {
                System.out.println("Introduce una sola letra.");
            } else if (juego.introducirLetra(entrada.charAt(0))) {
                System.out.println("La letra está.");
            } else {
                System.out.println("Esa letra no está.");
            }
        }
        teclado.close();
        System.out.println(Dibujo.dibujar(juego.getFallos()));
        System.out.println(juego.getPalabraOculta());
    }
}
