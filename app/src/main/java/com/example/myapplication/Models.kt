package com.example.myapplication

data class AppModel(
    val name: String,
    val category: String,
    val rating: Float,
    val color: Int
)

data class CategoryModel(
    val title: String,
    val apps: List<AppModel>
)

data class SuggestedAppModel(
    val name: String,
    val category: String,
    val subcategory: String,
    val rating: Float,
    val color: Int
)

sealed class CategoryItem {
    data class NormalCategory(val categoryModel: CategoryModel) : CategoryItem()
    data class SuggestedCategory(val columns: List<List<SuggestedAppModel>>) : CategoryItem()
}

// Student Model for Bài 1
data class Student(
    val studentId: String,
    val fullName: String
)

// Email Model for Bài 2
data class Email(
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val isStarred: Boolean = false,
    val avatarColor: Int
)

