package ahorcado;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class ListaPalabrasTest {

    @Test
    void laPalabraElegidaEsValida() {
        ListaPalabras lista = new ListaPalabras();
        for (int i = 0; i < 200; i++) {
            String palabra = lista.elegirPalabra();
            assertNotNull(palabra);
            assertFalse(palabra.isEmpty());
            assertTrue(palabra.matches("[a-z]+"));
        }
    }

    @Test
    void noSiempreSaleLaMismaPalabra() {
        ListaPalabras lista = new ListaPalabras();
        Set<String> distintas = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            distintas.add(lista.elegirPalabra());
        }
        assertTrue(distintas.size() > 1);
    }
}