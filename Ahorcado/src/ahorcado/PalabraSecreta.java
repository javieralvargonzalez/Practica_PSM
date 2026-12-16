package ahorcado;

public class PalabraSecreta {

    public static final int LONGITUD_MINIMA = 3;

    public static boolean esValida(String palabra) {
        if (palabra == null || palabra.length() < LONGITUD_MINIMA) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (c < 'a' || c > 'z') {
                return false;
            }
        }
        return true;
    }
}
