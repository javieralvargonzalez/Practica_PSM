package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MarcadorTest {

    @Test
    void empiezaEnCeroSinGanador() {
        Marcador marcador = new Marcador("Ana", "Luis");
        assertEquals("Ana 0 - 0 Luis", marcador.getResumen());
        assertFalse(marcador.hayGanador());
        assertNull(marcador.getGanador());
    }

    @Test
    void sumarPuntoAumentaSoloAEseJugador() {
        Marcador marcador = new Marcador("Ana", "Luis");
        marcador.sumarPunto("Ana");
        assertEquals("Ana 1 - 0 Luis", marcador.getResumen());
    }

    @Test
    void conDosPuntosTodaviaNoHayGanador() {
        Marcador marcador = new Marcador("Ana", "Luis");
        marcador.sumarPunto("Ana");
        marcador.sumarPunto("Ana");
        assertFalse(marcador.hayGanador());
    }

    @Test
    void conTresPuntosGanaEseJugador() {
        Marcador marcador = new Marcador("Ana", "Luis");
        marcador.sumarPunto("Ana");
        marcador.sumarPunto("Luis");
        marcador.sumarPunto("Ana");
        marcador.sumarPunto("Ana");
        assertTrue(marcador.hayGanador());
        assertEquals("Ana", marcador.getGanador());
    }

    @Test
    void tambienPuedeGanarElSegundoJugador() {
        Marcador marcador = new Marcador("Ana", "Luis");
        marcador.sumarPunto("Luis");
        marcador.sumarPunto("Luis");
        marcador.sumarPunto("Luis");
        assertEquals("Luis", marcador.getGanador());
    }
}
