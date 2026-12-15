package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PartidaFinalTest {

    @Test
    void alAdivinarTodasLasLetrasSeGana() {
        Partida partida = new Partida("casa");
        partida.probarLetra('c');
        partida.probarLetra('a');
        partida.probarLetra('s');
        assertEquals("Enhorabuena! Has ganado.", partida.getMensajeFinal());
    }

    @Test
    void alLlegarASeisErroresSePierde() {
        Partida partida = new Partida("casa");
        partida.probarLetra('b');
        partida.probarLetra('d');
        partida.probarLetra('e');
        partida.probarLetra('f');
        partida.probarLetra('g');
        partida.probarLetra('h');
        assertEquals("Has perdido. La palabra era: casa", partida.getMensajeFinal());
    }

    @Test
    void conLaPartidaRecienEmpezadaNoHayResultado() {
        Partida partida = new Partida("casa");
        assertEquals("La partida no ha terminado.", partida.getMensajeFinal());
    }
}
