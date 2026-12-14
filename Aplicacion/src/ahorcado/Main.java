package ahorcado;

import java.util.Random;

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
        System.out.println(juego.getPalabraOculta());
    }
}