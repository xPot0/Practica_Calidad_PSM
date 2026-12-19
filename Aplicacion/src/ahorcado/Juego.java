package ahorcado;

public class Juego {
    public static final int MAX_FALLOS = 6;

    private String palabra;
    private String letrasAcertadas = "";
    private String letrasUsadas = "";
    private int fallos = 0;

    public Juego(String palabra) {
        this.palabra = palabra.toLowerCase();
    }

    public boolean yaUsada(char letra) {
        return letrasUsadas.indexOf(Character.toLowerCase(letra)) >= 0;
    }

    public boolean introducirLetra(char letra) {
        letra = Character.toLowerCase(letra);
        boolean acierto = palabra.indexOf(letra) >= 0;

        if (yaUsada(letra)) {
            return acierto;
        }

        letrasUsadas += letra;
        if (acierto) {
            letrasAcertadas += letra;
        } else {
            fallos++;
        }
        return acierto;
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabra() {
        return palabra;
    }

    public boolean haTerminado() {
        return fallos >= MAX_FALLOS || !getPalabraOculta().contains("_");
    }

    public String getPalabraOculta() {
        String oculta = "";
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (letrasAcertadas.indexOf(c) >= 0) {
                oculta += c + " ";
            } else {
                oculta += "_ ";
            }
        }
        return oculta;
    }
}
