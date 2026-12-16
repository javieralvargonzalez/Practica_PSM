package ahorcado;

public class Roles {

    private String proponente;
    private String adivinador;

    public Roles(String jugador1, String jugador2) {
        this.proponente = jugador1;
        this.adivinador = jugador2;
    }

    public String getProponente() {
        return proponente;
    }

    public String getAdivinador() {
        return adivinador;
    }

    public void alternar() {
        String auxiliar = proponente;
        proponente = adivinador;
        adivinador = auxiliar;
    }
}