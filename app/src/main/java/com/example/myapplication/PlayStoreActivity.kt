package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PlayStoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playstore)

        val categoriesRecyclerView = findViewById<RecyclerView>(R.id.categoriesRecyclerView)

        categoriesRecyclerView.layoutManager = LinearLayoutManager(this)
        categoriesRecyclerView.adapter = MixedCategoryAdapter(getSampleData())
    }

    private fun getSuggestedData(): List<List<SuggestedAppModel>> {
        val allApps = listOf(
            SuggestedAppModel("Mech Assemble: Zombie Swarm", "Action", "Role Playing • Roguelike • Zombie", 4.8f, "#8B0000".toColorInt()),
            SuggestedAppModel("MU: Hồng Hoá Đạo", "Role Playing", "Role Playing", 4.8f, "#B22222".toColorInt()),
            SuggestedAppModel("War Inc: Rising", "Strategy", "Strategy • Tower defense", 4.9f, "#FFA500".toColorInt()),
            SuggestedAppModel("SHEIN-Shopping Online", "Shopping", "Shopping • Retailer", 4.1f, "#000000".toColorInt()),
            SuggestedAppModel("EA SPORTS App", "Sports", "Sports", 3.5f, "#0066CC".toColorInt()),
            SuggestedAppModel("Temu: Shop Like a Billionaire", "Shopping", "Shopping • Online marketplace", 4.6f, "#FF6700".toColorInt()),
            SuggestedAppModel("Amazon Shopping", "Shopping", "Shopping • Online Store", 4.4f, "#FF9900".toColorInt()),
            SuggestedAppModel("Zalando", "Shopping", "Shopping • Fashion", 4.2f, "#FF6900".toColorInt()),
            SuggestedAppModel("AliExpress", "Shopping", "Shopping • Marketplace", 4.3f, "#E62E04".toColorInt())
        )

        return allApps.chunked(3)
    }

    private fun getSampleData(): List<CategoryItem> {
        return listOf(
            CategoryItem.SuggestedCategory(getSuggestedData()),
            CategoryItem.NormalCategory(
                CategoryModel(
                    title = "Recommended for you",
                    apps = listOf(
                        AppModel("Suno - AI Music & Songs", "Music", 4.5f, "#FF6B35".toColorInt()),
                        AppModel("Claude by Anthropic", "Productivity", 4.6f, "#D4A574".toColorInt()),
                        AppModel("DramaBox - Short Drama", "Entertainment", 4.3f, "#FF1493".toColorInt()),
                        AppModel("Pinterest", "Social", 4.4f, "#E60023".toColorInt()),
                        AppModel("Instagram", "Social", 4.5f, "#E1306C".toColorInt()),
                        AppModel("TikTok", "Entertainment", 4.6f, "#000000".toColorInt())
                    )
                )
            )
        )
    }
}
