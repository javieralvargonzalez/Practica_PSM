package ahorcado;

public class Partida {

    private final String palabra;
    private final boolean[] descubiertas;

    public Partida(String palabra) {
        this.palabra = palabra;
        this.descubiertas = new boolean[palabra.length()];
    }

    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            if (descubiertas[i]) {
                sb.append(palabra.charAt(i));
            } else {
                sb.append('_');
            }
            if (i < palabra.length() - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
