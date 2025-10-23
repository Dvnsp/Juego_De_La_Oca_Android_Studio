package uvic.cat.oca

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var juego: JuegoDeLaOca
    private var isFirstTurn = true

    // Views
    private lateinit var turnInfoTextView: TextView
    private lateinit var positionsTextView: TextView
    private lateinit var diceTextView: TextView
    private lateinit var gameLogTextView: TextView
    private lateinit var nextTurnButton: Button
    private lateinit var restartButton: Button
    private lateinit var abandonButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialización de todas las views
        turnInfoTextView = findViewById(R.id.turn_info_textview)
        positionsTextView = findViewById(R.id.positions_textview)
        diceTextView = findViewById(R.id.dice_textview)
        gameLogTextView = findViewById(R.id.game_log_textview)
        nextTurnButton = findViewById(R.id.next_turn_button)
        restartButton = findViewById(R.id.restart_button)
        abandonButton = findViewById(R.id.abandon_button)

        iniciarPartida()

        // Listeners de los botones
        nextTurnButton.setOnClickListener {
            jugarUnTurno()
        }

        abandonButton.setOnClickListener {
            abandonarPartida()
        }

        restartButton.setOnClickListener {
            reiniciarPartida()
        }
    }

    private fun iniciarPartida() {
        val player1Name = intent.getStringExtra(Player2Activity.PLAYER_1_NAME_KEY) ?: "Jugador 1"
        val player2Name = intent.getStringExtra(Player2Activity.PLAYER_2_NAME_KEY) ?: "Jugador 2"

        val nombres = listOf(player1Name, player2Name)
        juego = JuegoDeLaOca(nombres)

        isFirstTurn = true //
        actualizarVisibilidad(false) //

        actualizarUI()
        nextTurnButton.isEnabled = true
        nextTurnButton.text = "Lanzar Dado"
    }

    private fun reiniciarPartida() {
        juego.reiniciarJuego()

        isFirstTurn = true
        actualizarVisibilidad(false)

        actualizarUI()
        nextTurnButton.isEnabled = true
        nextTurnButton.text = "Lanzar Dado"
    }

    private fun abandonarPartida() {
        val intent = Intent(this, WelcomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    private fun jugarUnTurno() {
        if (juego.isJuegoFinalizado) return

        if (isFirstTurn) {
            actualizarVisibilidad(true)
            isFirstTurn = false
        }

        val resultado = juego.realizarTurno()

        gameLogTextView.text = resultado.mensaje

        if (resultado.tirada > 0) {
            diceTextView.text = resultado.tirada.toString()
        }
        actualizarUI()

        if (juego.isJuegoFinalizado) {
            lanzarPantallaGanador()
        }
    }



    private fun lanzarPantallaGanador() {
        val ganador = juego.ganador?.nickname ?: "Desconocido"

        nextTurnButton.isEnabled = false
        nextTurnButton.text = "Partida Finalizada"

        val intent = Intent(this, WinnerActivity::class.java)
        intent.putExtra(WinnerActivity.WINNER_NAME_KEY, ganador)

        val playerNames = juego.jugadores.map { it.nickname }
        intent.putStringArrayListExtra(WinnerActivity.PLAYER_NAMES_KEY, ArrayList(playerNames))

        startActivity(intent)
        finish()
    }

    private fun actualizarUI() {
        turnInfoTextView.text = "Turno de: ${juego.jugadorActual.nickname}"
        positionsTextView.text = juego.obtenerEstadoJugadores()
    }

    private fun actualizarVisibilidad(mostrar: Boolean) {
        val visibilidad = if (mostrar) View.VISIBLE else View.INVISIBLE
        positionsTextView.visibility = visibilidad
        diceTextView.visibility = visibilidad

        gameLogTextView.visibility = if (mostrar) visibilidad else View.INVISIBLE
        if (!mostrar) {
            gameLogTextView.text = "¡Partida iniciada! Pulsa para lanzar el dado."
        }
    }
}
