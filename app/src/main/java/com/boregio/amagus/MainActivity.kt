package com.boregio.amagus

import android.media.Image
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import java.util.ArrayList

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val input = findViewById<TextInputEditText>(R.id.editTextMensagem)
        val sendButton = findViewById<ImageView>(R.id.imageView4)
        val textArea = findViewById<TextView>(R.id.textView)
        val conversa = mutableListOf<String>()

        sendButton.setOnClickListener {
            val mensagem = input.text?.toString().orEmpty()
            if (mensagem.isNotBlank()) {
                conversa.add("- "+mensagem)
                textArea.text = conversa.joinToString(separator = "\n")
                input.text?.clear()
            }
        }
    }
}