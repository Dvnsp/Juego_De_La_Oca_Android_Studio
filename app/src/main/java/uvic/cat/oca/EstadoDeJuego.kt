import uvic.cat.oca.Jugador

sealed interface EstadoDeJuego {

    data class MovimientoNormal(
        val jugador: Jugador,
        val tirada: Int,
        val casillaFinal: Int
    ) : EstadoDeJuego


    data class CasillaOca(
        val jugador: Jugador,
        val tirada: Int,
        val casillaOca: Int
    ) : EstadoDeJuego

    data class Finalizado(
        val ganador: Jugador
    ) : EstadoDeJuego

    data class TurnoActivo(
        val jugadorActual: Jugador
    ) : EstadoDeJuego
}