package com.example.secondokotlinbottoneetesto


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView


class MainActivity : AppCompatActivity() {

    private lateinit var miaTextView: TextView
    private lateinit var mioBottone: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        miaTextView = findViewById(R.id.myTextView)
        mioBottone = findViewById(R.id.myButton)

        mioBottone.setOnClickListener {
            miaTextView.text = "Funziona!"
        }
    }
}