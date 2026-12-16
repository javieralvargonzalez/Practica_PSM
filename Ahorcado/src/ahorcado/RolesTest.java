package ahorcado;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RolesTest {

    @Test
    void alInicioProponeElPrimerJugador() {
        Roles roles = new Roles("Ana", "Luis");
        assertEquals("Ana", roles.getProponente());
        assertEquals("Luis", roles.getAdivinador());
    }

    @Test
    void alternarIntercambiaLosRoles() {
        Roles roles = new Roles("Ana", "Luis");
        roles.alternar();
        assertEquals("Luis", roles.getProponente());
        assertEquals("Ana", roles.getAdivinador());
    }

    @Test
    void alternarDosVecesVuelveAlInicio() {
        Roles roles = new Roles("Ana", "Luis");
        roles.alternar();
        roles.alternar();
        assertEquals("Ana", roles.getProponente());
    }
}
