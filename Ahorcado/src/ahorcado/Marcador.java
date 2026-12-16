package ahorcado;

public class Marcador {

    private String jugador1;
    private String jugador2;
    private int puntos1 = 0;
    private int puntos2 = 0;
    
    public Marcador(String jugador1, String jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    public void sumarPunto(String jugador) {
        if (jugador.equals(jugador1)) {
            puntos1++;
        } else {
            puntos2++;
        }
    }

    public boolean hayGanador() {
        return puntos1 >= 3 || puntos2 >= 3;
    }

    public String getGanador() {
        if (puntos1 >= 3) {
            return jugador1;
        }
        if (puntos2 >= 3) {
            return jugador2;
        }
        return null;
    }

    public String getResumen() {
        return jugador1 + " " + puntos1 + " - " + puntos2 + " " + jugador2;
    }
}