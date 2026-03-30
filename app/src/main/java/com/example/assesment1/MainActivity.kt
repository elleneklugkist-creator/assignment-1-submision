package com.example.assesment1

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
class MainActivity : AppCompatActivity() {
    lateinit var editImput: EditText
    lateinit var txtResult: TextView

    lateinit var btnReset: Button
    lateinit var btnProsses: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        editImput = findViewById(R.id.editImput)
        txtResult = findViewById(R.id.txtResult)
        btnReset= findViewById(R.id.btnReset)
        btnProsses.setOnClickListener {
            val userInput = editImput.text.toString()
                .trim()
                .lowercase()

            if (userInput.contains("morning")) {
                txtResult.text = "Good morning!😁😁😁Hope you have a wonderful day today. Love you! ☕ text to a family member"
            } else if (userInput == "midday") {
                txtResult.text = "Hi! Just wanted to send a quick thank you! Much appreciated! 🙌💼 text to a collegue"
            } else if (userInput.contains("afternoon")) {
                txtResult.text = "I saw this and thought of you This is literally us!😂🔗"
            } else if (userInput.contains("Afternoon snacktime"))  {
                txtResult.text == "Just wanted to say I’m thinking of you! Hope everything is going well. 💭✨💛"
            } else if (userInput == "dinner") {
                txtResult.text == "Hey! Do you have a minute for a super quick catch-up call? Miss your face!🦋🩷💛 text to a friend"
            } else if (userInput.contains("night time")) {
                txtResult.text == "This is so lovely! You look amazing and it looks like you’re having the best time.😍💕😘😁 leave a comment on a friends post"
            } else {
                txtResult.text = "Cora please enter the correct time of day"
            }

        }
        btnReset.setOnClickListener {
            editImput.text.clear()
            txtResult.text = ""
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        }




}