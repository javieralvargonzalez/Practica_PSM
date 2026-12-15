package ahorcado;

import java.util.HashSet;
import java.util.Set;

public class Partida {

    private final String palabra;
    private final boolean[] descubiertas;
    private final Set<Character> letrasProbadas = new HashSet<>();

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
    
    
    
    public boolean yaProbada(char letra) {
        return letrasProbadas.contains(Character.toLowerCase(letra));
    }

    public boolean probarLetra(char letra) {
        char minuscula = Character.toLowerCase(letra);
        letrasProbadas.add(minuscula);
        boolean acierto = false;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == minuscula) {
                descubiertas[i] = true;
                acierto = true;
            }
        }
        return acierto;
    }

    public boolean estaCompleta() {
        for (boolean descubierta : descubiertas) {
            if (!descubierta) {
                return false;
            }
        }
        return true;
    }

    public String getPalabra() {
        return palabra;
    } 
}
