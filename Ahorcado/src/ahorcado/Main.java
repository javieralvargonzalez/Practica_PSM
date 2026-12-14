package ahorcado;

public class Main {

    public static void main(String[] args) {
        ListaPalabras lista = new ListaPalabras();
        Partida partida = new Partida(lista.elegirPalabra());
        System.out.println(partida.getPalabraOculta());
    }
}