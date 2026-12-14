package ahorcado;

import java.util.Random;

public class ListaPalabras {

    private static final String[] PALABRAS = {
        "casa", "perro", "ordenador", "teclado", "montana",
        "ventana", "bicicleta", "guitarra", "naranja", "universidad"};

    private final Random generador = new Random();

    public String elegirPalabra() {
        int posicion = generador.nextInt(PALABRAS.length);
        return PALABRAS[posicion];
    }
}
