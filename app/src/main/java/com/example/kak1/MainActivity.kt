package com.example.kak1

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var edittextname: EditText
    private lateinit var buttonwelcome: Button
    private lateinit var textview: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edittextname = findViewById(R.id.edittextname)
        buttonwelcome = findViewById(R.id.buttonwelcome)
        textview = findViewById(R.id.textview)
        buttonwelcome.setOnClickListener {
            val name = edittextname.text.toString()
          val welcomemessage = "welcome, $name!"
            textview.text = welcomemessage

        }
    }
}


}
