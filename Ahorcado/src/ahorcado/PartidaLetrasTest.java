package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PartidaLetrasTest {

    @Test
    void letraQueAciertaSeMuestraEnTodasSusPosiciones() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('a'));
        assertEquals("_ a _ a", partida.getPalabraOculta());
    }

    @Test
    void letraQueNoEstaNoCambiaLaPalabra() {
        Partida partida = new Partida("casa");
        assertFalse(partida.probarLetra('z'));
        assertEquals("_ _ _ _", partida.getPalabraOculta());
    }

    @Test
    void lasMayusculasCuentanComoMinusculas() {
        Partida partida = new Partida("casa");
        assertTrue(partida.probarLetra('A'));
        assertEquals("_ a _ a", partida.getPalabraOculta());
    }

    @Test
    void unaLetraProbadaQuedaRegistrada() {
        Partida partida = new Partida("casa");
        assertFalse(partida.yaProbada('c'));
        partida.probarLetra('c');
        assertTrue(partida.yaProbada('c'));
        assertTrue(partida.yaProbada('C'));
    }

    @Test
    void laPalabraSeCompletaCuandoSeAciertanTodasLasLetras() {
        Partida partida = new Partida("casa");
        assertFalse(partida.estaCompleta());
        partida.probarLetra('c');
        partida.probarLetra('a');
        assertFalse(partida.estaCompleta());
        partida.probarLetra('s');
        assertTrue(partida.estaCompleta());
        assertEquals("c a s a", partida.getPalabraOculta());
    }
}
