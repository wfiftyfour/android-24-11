package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupButtons()
    }

    private fun setupButtons() {
        val cardStudentManagement = findViewById<MaterialCardView>(R.id.cardStudentManagement)
        val cardGmail = findViewById<MaterialCardView>(R.id.cardGmail)
        val cardPlayStore = findViewById<MaterialCardView>(R.id.cardPlayStore)

        cardStudentManagement.setOnClickListener {
            startActivity(Intent(this, StudentManagementActivity::class.java))
        }

        cardGmail.setOnClickListener {
            startActivity(Intent(this, GmailActivity::class.java))
        }

        cardPlayStore.setOnClickListener {
            startActivity(Intent(this, PlayStoreActivity::class.java))
        }
    }
}
