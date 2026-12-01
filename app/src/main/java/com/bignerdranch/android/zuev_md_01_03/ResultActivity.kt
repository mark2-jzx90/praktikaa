package com.bignerdranch.android.zuev_md_01_03

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        val tvMetersResult = findViewById<TextView>(R.id.tvMetersResult)
        val tvFinalResult = findViewById<TextView>(R.id.tvFinalResult)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val meters = intent.getIntExtra("METERS", 0)
        val result = intent.getDoubleExtra("RESULT", 0.0)

        tvMetersResult.text = "Количество метров: $meters"
        tvFinalResult.text = "Результат: $result тыс. рублей"

        btnRegister.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}