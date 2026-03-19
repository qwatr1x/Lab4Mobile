package com.example.fourthlab.data

data class Place(
    val id: Int,
    val titleResId: Int,
    val shortDescResId: Int,
    val fullDescResId: Int,
    val addressResId: Int,
    val hoursResId: Int,
    val imageResId: Int,
    val category: Category
)

enum class Category {
    ATTRACTIONS, PARKS, CAFES
}