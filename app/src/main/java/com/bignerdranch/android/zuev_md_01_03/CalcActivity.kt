package com.bignerdranch.android.zuev_md_01_03

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CalcActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calc)
        val spinnerType = findViewById<Spinner>(R.id.spinnerType)
        val etMetres = findViewById<EditText>(R.id.etMeters)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvBack = findViewById<ImageButton>(R.id.tvBack)

        val types = arrayOf("1-о комнатная квартира", "2-ух комнатная квартира", "3-ёх комнатная квартира", "Студия")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerType.adapter = adapter
        tvBack?.setOnClickListener{
            finish()
        }
        btnCalculate.setOnClickListener{
            val metersStr = etMetres.text.toString()
            if(metersStr.length ==0){
                Toast.makeText(this, "Введите количество метров", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var meters = 0
            try{
                meters = Integer.parseInt(metersStr)
            } catch (e: Exception){
                Toast.makeText(this, "Введите целое число", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedType = spinnerType.selectedItemPosition
            var result = 0.0
            val costPerMeter = 5000.0
            when(selectedType){
                0 -> result = costPerMeter * meters * 1.4
                1 -> result = costPerMeter * meters
                2 -> result = costPerMeter * meters * 0.0
                3 -> result = costPerMeter * meters *1.1
            }
            val intent = Intent(this,ResultActivity::class.java)
            intent.putExtra("METERS", meters)
            intent.putExtra("RESULT", result)
            startActivity(intent)
        }
    }
}