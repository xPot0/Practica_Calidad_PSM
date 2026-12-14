package ahorcado;

public class Juego {
    private String palabra;

    public Juego(String palabra) {
        this.palabra = palabra.toLowerCase();
    }

    public String getPalabraOculta() {
        String oculta = "";
        for (int i = 0; i < palabra.length(); i++) {
            oculta += "_ ";
        }
        return oculta;
    }
}