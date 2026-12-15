package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PartidaErroresTest {

    @Test
    void unaLetraQueFallaSumaUnError() {
        Partida partida = new Partida("casa");
        partida.probarLetra('z');
        assertEquals(1, partida.getErrores());
    }

    @Test
    void unaLetraQueAciertaNoSumaErrores() {
        Partida partida = new Partida("casa");
        partida.probarLetra('a');
        assertEquals(0, partida.getErrores());
    }

    @Test
    void conCincoErroresTodaviaNoSePierde() {
        Partida partida = new Partida("casa");
        partida.probarLetra('b');
        partida.probarLetra('d');
        partida.probarLetra('e');
        partida.probarLetra('f');
        partida.probarLetra('g');
        assertFalse(partida.haPerdido());
    }

    @Test
    void conSeisErroresSePierde() {
        Partida partida = new Partida("casa");
        partida.probarLetra('b');
        partida.probarLetra('d');
        partida.probarLetra('e');
        partida.probarLetra('f');
        partida.probarLetra('g');
        partida.probarLetra('h');
        assertTrue(partida.haPerdido());
    }
}
