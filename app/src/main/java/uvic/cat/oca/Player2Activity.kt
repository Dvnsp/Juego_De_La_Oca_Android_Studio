package uvic.cat.oca

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Player2Activity : AppCompatActivity() {

    companion object {
        const val PLAYER_1_NAME_KEY = "PLAYER_1_NAME"
        const val PLAYER_2_NAME_KEY = "PLAYER_2_NAME"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player2)

        val startGameButton: Button = findViewById(R.id.start_game_button)
        val nameInput: EditText = findViewById(R.id.player2_name_input)
        val player1Name = intent.getStringExtra(PLAYER_1_NAME_KEY)

        if (player1Name == null) {
            Toast.makeText(this, "Error: no se encontró el Jugador 1", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        startGameButton.setOnClickListener {
            val player2Name = nameInput.text.toString().trim()

            if (player2Name.isEmpty()) {
                Toast.makeText(this, "Por favor, ingresa un nombre", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra(PLAYER_1_NAME_KEY, player1Name)
                intent.putExtra(PLAYER_2_NAME_KEY, player2Name)
                startActivity(intent)
                finishAffinity()
            }
        }
    }
}
    