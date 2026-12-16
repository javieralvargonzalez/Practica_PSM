package ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ListaPalabras lista = new ListaPalabras();
        
        System.out.println("1. Jugar contra el sistema");
        System.out.println("2. Jugar dos jugadores");
        System.out.print("Elige modo: ");
        boolean dosJugadores = teclado.nextLine().trim().equals("2");
        
        int rondas = 1;
        if (dosJugadores) {
            rondas = 5;
        }
        
        
        Roles roles = new Roles("Jugador 1", "Jugador 2");

        Marcador marcador = new Marcador("Jugador 1", "Jugador 2");
        
        for (int ronda = 1; ronda <= rondas; ronda++) {
            Partida partida;
            if (dosJugadores) {
                System.out.println("Ronda " + ronda);
                partida = new Partida(pedirPalabra(roles, teclado));
                limpiarPantalla();
                System.out.println(roles.getAdivinador() + ", te toca adivinar.");
            } else {
                partida = new Partida(lista.elegirPalabra());
            }
 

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
            
            if (dosJugadores) {
                if (partida.estaCompleta()) {
                    marcador.sumarPunto(roles.getAdivinador());
                } else if (partida.haPerdido()) {
                    marcador.sumarPunto(roles.getProponente());
                }
                System.out.println("Marcador: " + marcador.getResumen());
            }

            roles.alternar();

            if (marcador.hayGanador()) {
                break;
            }
           
        }
        
        
        if (marcador.hayGanador()) {
            System.out.println("El ganador es " + marcador.getGanador() + ".");
        }
            
        teclado.close();
    }
        
        private static String pedirPalabra(Roles roles, Scanner teclado) {
            String palabra = "";
            while (!PalabraSecreta.esValida(palabra)) {
                System.out.print(roles.getProponente() + ", escribe la palabra secreta: ");
                palabra = teclado.nextLine().trim().toLowerCase();
            }
            return palabra;
        }

        private static void limpiarPantalla() {
            for (int i = 0; i < 40; i++) {
                System.out.println();
            }
        }
}