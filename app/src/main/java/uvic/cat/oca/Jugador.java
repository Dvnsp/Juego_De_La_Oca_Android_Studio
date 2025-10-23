package uvic.cat.oca;

public class Jugador extends Persona {    private String colorFicha;
    private int casilla;
    //  Para gestionar Posada, Pozo, Cárcel, etc.
    private int turnosPenalizado;

    // Constructor que hereda
    public Jugador(String nickname, int edad, String colorficha, int casilla) {
        super(nickname, edad);
        this.colorFicha = colorficha;
        this.casilla = casilla;
        this.turnosPenalizado = 0; // Empieza sin penalización
    }

    // Getters y Setters
    public int getCasilla() {
        return casilla;
    }

    public void setCasilla(int casilla) {
        this.casilla = casilla;
    }

    public String getColorFicha() {
        return colorFicha;
    }

    public void setColorficha(String colorFicha) {
        this.colorFicha = colorFicha;
    }

    // --- ¡NUEVOS MÉTODOS PARA PENALIZACIÓN! ---
    public int getTurnosPenalizado() {
        return turnosPenalizado;
    }

    public void setTurnosPenalizado(int turnos) {
        this.turnosPenalizado = turnos;
    }

    public boolean estaPenalizado() {
        return this.turnosPenalizado > 0;
    }

    public int reducirPenalizacion() {
        if (this.turnosPenalizado > 0) {
            this.turnosPenalizado--;
        }
        return this.turnosPenalizado;
    }

    //  Métodos del juego
    public void sumarCasillas(int casillasASumar){
        this.casilla += casillasASumar;
    }

    // Getters heredados
    @Override
    public int getEdad() {
        return super.getEdad();
    }

    @Override
    public String getNickname() {
        return super.getNickname();
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "nickname='" + getNickname() + '\'' +
                ", edad='" + getEdad() + '\'' +
                ", colorficha='" + colorFicha + '\'' +
                ", casilla=" + casilla +
                ", penalizado=" + turnosPenalizado + // ¡NUEVO!
                '}';
    }
}
