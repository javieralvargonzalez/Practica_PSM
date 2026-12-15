package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DibujoTest {

    @Test
    void sinErroresNoHayCabeza() {
        assertFalse(Dibujo.etapa(0).contains("O"));
    }

    @Test
    void conUnErrorSeDibujaLaCabeza() {
        assertTrue(Dibujo.etapa(1).contains("O"));
    }

    @Test
    void conSeisErroresSeVenLasDosPiernas() {
        assertTrue(Dibujo.etapa(6).contains("/ \\"));
    }

    @Test
    void unNumeroNegativoDibujaLoMismoQueCero() {
        assertEquals(Dibujo.etapa(0), Dibujo.etapa(-1));
    }
}