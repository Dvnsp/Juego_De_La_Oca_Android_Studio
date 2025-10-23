package uvic.cat.oca

import java.util.Random


data class ResultadoTurno(
    val mensaje: String,
    val tirada: Int
)

class JuegoDeLaOca(nombresJugadores: List<String>) {

    // ESTADO DEL JUEGO
    private val partida: Partida
    private var indiceJugadorActual = 0
    private val casillaMeta = 63
    private val random: Random = Random()

    //  DEFINICIÓN DE CASILLAS ESPECIALES

    private val ocas = mapOf(5 to 9, 9 to 14, 14 to 18, 18 to 23, 23 to 27, 27 to 32, 32 to 36, 36 to 41, 41 to 45, 45 to 50, 50 to 54, 54 to 59, 59 to 63)
    private val puentes = mapOf(6 to 12, 12 to 6)
    private val dados = mapOf(26 to 53, 53 to 26)
    private val posada = setOf(19)
    private val pozo = setOf(31)
    private val laberinto = setOf(42)
    private val carcel = setOf(52)
    private val muerte = setOf(58)

    // CONSTRUCTOR
    init {

        val colores = listOf("Rojo", "Azul", "Verde", "Amarillo")
        val jugadores = nombresJugadores.mapIndexed { index, nombre ->
            Jugador(nombre, 0, colores[index % colores.size], 1)
        }
        this.partida = Partida(jugadores.toMutableList())
    }

    // GETTERS

    val jugadorActual: Jugador
        get() = this.partida.getJugadores()[indiceJugadorActual]
    val jugadores: List<Jugador>
        get() = this.partida.getJugadores()
    val ganador: Jugador?
        get() = this.partida.getJugadores().find { it.getCasilla() == casillaMeta }

    val isJuegoFinalizado: Boolean
        get() = this.ganador != null

    //  MÉTODOS PRIVADOS
    private fun tirarDado(): Int {
        return random.nextInt(6) + 1
    }

    private fun siguienteJugador() {
        indiceJugadorActual = (indiceJugadorActual + 1) % this.partida.getJugadores().size
    }

    fun realizarTurno(): ResultadoTurno {
        val jugador = this.jugadorActual
        var mensajePrincipal: String
        var tirada = 0
        var pasarTurno = true

        if (jugador.estaPenalizado()) {
            jugador.reducirPenalizacion()
            val turnosRestantes = jugador.getTurnosPenalizado()
            mensajePrincipal = "${jugador.getNickname()} está en la Posada/Pozo. Pierde el turno. Le quedan $turnosRestantes turnos de castigo."
            siguienteJugador()
            return ResultadoTurno(mensajePrincipal, 0) // No hay tirada
        }

        tirada = tirarDado()
        var nuevaPosicion = jugador.getCasilla() + tirada

        if (nuevaPosicion > casillaMeta) {
            val exceso = nuevaPosicion - casillaMeta
            nuevaPosicion = casillaMeta - exceso
            mensajePrincipal = "${jugador.getNickname()} ha sacado un $tirada. ¡Se pasa! Retrocede $exceso casillas hasta la $nuevaPosicion."
        } else {
            mensajePrincipal = "${jugador.getNickname()} ha sacado un $tirada y avanza a la casilla $nuevaPosicion."
        }
        jugador.setCasilla(nuevaPosicion)


        var mensajeEspecial = ""
        when (nuevaPosicion) {

            in ocas -> {
                val destino = ocas[nuevaPosicion]!!
                jugador.setCasilla(destino)
                mensajeEspecial = "\n¡De oca a oca! Salta a la casilla $destino y vuelve a tirar."
                pasarTurno = false
            }

            in puentes -> {
                val destino = puentes[nuevaPosicion]!!
                jugador.setCasilla(destino)
                mensajeEspecial = "\n¡De puente a puente! Salta a la casilla $destino."
            }

            in dados -> {
                val destino = dados[nuevaPosicion]!!
                jugador.setCasilla(destino)
                mensajeEspecial = "\n¡De dados a dados! Salta a la $destino y vuelve a tirar."
                pasarTurno = false // ¡CLAVE! El jugador repite turno
            }

            in posada -> {
                jugador.setTurnosPenalizado(1)
                mensajeEspecial = "\n¡Cae en la Posada! Pierde 1 turno."
            }

            in pozo -> {
                jugador.setTurnosPenalizado(2)
                mensajeEspecial = "\n¡Cae en el Pozo! Pierde 2 turnos."
            }

            in carcel -> {
                jugador.setTurnosPenalizado(3)
                mensajeEspecial = "\n¡Cae en la Cárcel! Pierde 3 turnos."
            }

            in laberinto -> {
                jugador.setTurnosPenalizado(2)
                mensajeEspecial = "\n¡Se pierde en el Laberinto! Pierde 2 turnos."
            }

            in muerte -> {
                jugador.setCasilla(1)
                mensajeEspecial = "\n¡¡Calavera!! Vuelve a la casilla 1."
            }
        }

        if (pasarTurno && !isJuegoFinalizado) {
            siguienteJugador()
        }

        return ResultadoTurno(mensajePrincipal + mensajeEspecial, tirada)
    }
    fun reiniciarJuego() {
        this.partida.getJugadores().forEach { jugador ->
            jugador.setCasilla(1)
            jugador.setTurnosPenalizado(0)
        }
        this.indiceJugadorActual = 0
    }

    fun obtenerEstadoJugadores(): String {
        return this.partida.getJugadores().joinToString("\n") { jugador ->
            val estado = if (jugador.estaPenalizado()) {
                "(está Penalizado: ${jugador.getTurnosPenalizado()} turnos restantes)"
            } else {
                "está en la Casilla ${jugador.getCasilla()}"
            }
            "${jugador.getNickname()} $estado"
        }
    }
}
