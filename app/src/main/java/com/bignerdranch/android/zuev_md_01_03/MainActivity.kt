package com.bignerdranch.android.zuev_md_01_03

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etLogin = findViewById<EditText>(R.id.etLogin)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener{
            val login = etLogin.text.toString()
            val password = etPassword.text.toString()
            if(login.length == 0 || password.length==0){
                Toast.makeText(this, "Введите логин и пароль", Toast.LENGTH_SHORT).show()
            } else{
                val intent = Intent(this, CalcActivity::class.java)
                startActivity(intent)
            }
        }
    }
}