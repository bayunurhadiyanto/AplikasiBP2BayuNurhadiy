package com.example.aplikasibp2bayunurhadiy

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvWelcomeMessage: TextView = findViewById(R.id.tv_welcome_message)
        val btnWebsite: Button = findViewById(R.id.btn_website)

        val username = intent.getStringExtra("EXTRA_USERNAME")
        tvWelcomeMessage.text = "Selamat Datang, $username!"

        btnWebsite.setOnClickListener {
            val openWebsite = Intent(Intent.ACTION_VIEW, Uri.parse("https://amikom.ac.id"))
            startActivity(openWebsite)
        }
    }
}
