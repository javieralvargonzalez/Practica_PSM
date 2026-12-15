package ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ListaPalabras lista = new ListaPalabras();
        Partida partida = new Partida(lista.elegirPalabra());
        Scanner teclado = new Scanner(System.in);

            while (!partida.estaCompleta() && !partida.haPerdido()) {
            	System.out.println(Dibujo.etapa(partida.getErrores()));
                System.out.println(partida.getPalabraOculta());
                System.out.println("Errores: " + partida.getErrores() + "/" + Partida.MAX_ERRORES);
                System.out.print("Introduce una letra: ");
                if (!teclado.hasNextLine()) {
                    break;
                }
                String entrada = teclado.nextLine().trim().toLowerCase();

                if (entrada.length() != 1 || entrada.charAt(0) < 'a' || entrada.charAt(0) > 'z') {
                    System.out.println("Introduce una sola letra.");
                    continue;
                }

                char letra = entrada.charAt(0);
                if (partida.yaProbada(letra)) {
                    System.out.println("Ya has probado esa letra.");
                } else if (partida.probarLetra(letra)) {
                    System.out.println("Correcto.");
                } else {
                    System.out.println("No esta en la palabra.");
                }
            }

            System.out.println(Dibujo.etapa(partida.getErrores()));
            System.out.println(partida.getPalabraOculta());
            System.out.println(partida.getMensajeFinal());
            
            teclado.close();
    }
}