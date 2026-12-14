package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PartidaTest {

    @Test
    void palabraDeCuatroLetras() {
        assertEquals("_ _ _ _", new Partida("casa").getPalabraOculta());
    }

    @Test
    void palabraDeUnaLetra() {
        assertEquals("_", new Partida("a").getPalabraOculta());
    }

    @Test
    void palabraDeDoceLetras() {
        String resultado = new Partida("abcdefghijkl").getPalabraOculta();
        assertEquals(23, resultado.length());
        assertEquals(12, resultado.chars().filter(c -> c == '_').count());
    }
}