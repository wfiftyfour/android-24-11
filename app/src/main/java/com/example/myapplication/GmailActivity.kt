package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GmailActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var emailAdapter: EmailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gmail)

        recyclerView = findViewById(R.id.recyclerViewEmails)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val emailList = listOf(
            Email(
                sender = "Edurila.com",
                subject = "$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to Learn Web Designin...",
                time = "12:34 PM",
                isStarred = true,
                avatarColor = "#4285F4".toColorInt()
            ),
            Email(
                sender = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                isStarred = true,
                avatarColor = "#EA4335".toColorInt()
            ),
            Email(
                sender = "Tuto.com",
                subject = "8h de formation gratuite et les nouvea...",
                preview = "Photoshop, SEO, Blender, CSS, WordPre...",
                time = "11:04 AM",
                isStarred = false,
                avatarColor = "#34A853".toColorInt()
            ),
            Email(
                sender = "support",
                subject = "Société Ovh : suivi de vos services - hp...",
                preview = "SAS OVH - http://www.ovh.com 2 rue K...",
                time = "10:26 AM",
                isStarred = false,
                avatarColor = "#9E9E9E".toColorInt()
            ),
            Email(
                sender = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, builda...",
                time = "9:45 AM",
                isStarred = false,
                avatarColor = "#4A90E2".toColorInt()
            ),
            Email(
                sender = "GitHub",
                subject = "[GitHub] Your security alert",
                preview = "We found a potential security vulnerability...",
                time = "Yesterday",
                isStarred = false,
                avatarColor = "#24292E".toColorInt()
            ),
            Email(
                sender = "Stack Overflow",
                subject = "New questions for android",
                preview = "5 new questions about android are waiting...",
                time = "Yesterday",
                isStarred = true,
                avatarColor = "#F48024".toColorInt()
            ),
            Email(
                sender = "Netflix",
                subject = "New releases this week",
                preview = "Check out what's new on Netflix this week...",
                time = "2 days ago",
                isStarred = false,
                avatarColor = "#E50914".toColorInt()
            ),
            Email(
                sender = "LinkedIn",
                subject = "You have 3 new connections",
                preview = "See who wants to connect with you...",
                time = "2 days ago",
                isStarred = false,
                avatarColor = "#0077B5".toColorInt()
            )
        )

        emailAdapter = EmailAdapter(emailList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = emailAdapter
    }
}
