package models

data class Product(
    val category: Category,
    val name: String,
    val price: Double
)