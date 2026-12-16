package ahorcado;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PalabraSecretaTest {

    @Test
    void aceptaUnaPalabraNormal() {
        assertTrue(PalabraSecreta.esValida("casa"));
    }

    @Test
    void rechazaUnaPalabraMuyCorta() {
        assertFalse(PalabraSecreta.esValida("ab"));
    }

    @Test
    void rechazaNumerosYEspacios() {
        assertFalse(PalabraSecreta.esValida("casa1"));
        assertFalse(PalabraSecreta.esValida("mi casa"));
    }

    @Test
    void rechazaVaciaONula() {
        assertFalse(PalabraSecreta.esValida(""));
        assertFalse(PalabraSecreta.esValida(null));
    }
}
