package ahorcado;

public class Juego {
    private String palabra;
    private String letrasAcertadas = "";

    public Juego(String palabra) {
        this.palabra = palabra.toLowerCase();
    }

    public boolean introducirLetra(char letra) {
        letra = Character.toLowerCase(letra);
        if (palabra.indexOf(letra) >= 0) {
            letrasAcertadas += letra;
            return true;
        }
        return false;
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
