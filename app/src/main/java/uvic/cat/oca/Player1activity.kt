package uvic.cat.oca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Player1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player1)

        val nextButton: Button = findViewById(R.id.next_button_player1)
        val nameInput: EditText = findViewById(R.id.player1_name_input)

        nextButton.setOnClickListener {
            val playerName = nameInput.text.toString().trim()

            if (playerName.isEmpty()) {
                Toast.makeText(this, "Por favor, ingresa un nombre", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, Player2Activity::class.java)

                intent.putExtra(Player2Activity.PLAYER_1_NAME_KEY, playerName)
                startActivity(intent)
            }
        }
    }
}
    