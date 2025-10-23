package uvic.cat.oca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.ArrayList

class WinnerActivity : AppCompatActivity() {

    companion object {
        const val WINNER_NAME_KEY = "WINNER_NAME"
        const val PLAYER_NAMES_KEY = "PLAYER_NAMES"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_winner)

        val winnerNameTextView: TextView = findViewById(R.id.winner_name_textview)
        val repeatGameButton: Button = findViewById(R.id.repeat_game_button)
        val newGameButton: Button = findViewById(R.id.new_game_button)

        val winnerName = intent.getStringExtra(WINNER_NAME_KEY) ?: "Desconocido"
        val playerNames = intent.getStringArrayListExtra(PLAYER_NAMES_KEY)

        winnerNameTextView.text = "¡El ganador es: $winnerName!"

        newGameButton.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        repeatGameButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(Player2Activity.PLAYER_1_NAME_KEY, playerNames?.get(0))
            intent.putExtra(Player2Activity.PLAYER_2_NAME_KEY, playerNames?.get(1))
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
