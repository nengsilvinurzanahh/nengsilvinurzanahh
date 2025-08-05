package com.example.nsilvii

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = UserDatabaseHelper(this)

        val etUsername = findViewById<EditText>(R.id.ussername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

//            if (username == "admin" && password == "1234") {
//                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }

//            Toast.makeText(this, username + password, Toast.LENGTH_SHORT).show()

            val isValid = dbHelper.checkUser(username, password)
//            Toast.makeText(this, isValid.toString(), Toast.LENGTH_SHORT).show()
            if (isValid) {
                Toast.makeText(this,"Login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, create::class.java)

                intent.putExtra("username", username) //Kirim data username
                startActivity(intent)
                //Tutup LoginActivity agar tidak bisa balik pakai tombol back
                finish()
            } else {
                Toast.makeText(this, "Username atau password salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
