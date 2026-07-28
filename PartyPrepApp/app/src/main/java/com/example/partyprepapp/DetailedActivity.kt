package com.example.partyprepapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed)

        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val names = intent.getStringArrayExtra("names")
        val categories = intent.getStringArrayExtra("categories")
        val quantities = intent.getStringArrayExtra("quantities")
        val comments = intent.getStringArrayExtra("comments")

        var output = ""

        if (names != null) {
            for (i in names.indices) {
                output += "Name: ${names[i]}\n"
                output += "Category: ${categories!![i]}\n"
                output += "Quantity: ${quantities!![i]}\n"
                output += "Comment: ${comments!![i]}\n\n"
            }
        }

        txtDisplay.text = output

        btnBack.setOnClickListener {
            finish()
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}