import models.Product
import java.io.File

class Buy {

    fun buy(basket: MutableList<Product>) {
        if (basket.isEmpty()) {
            println("Корзина пуста, нечего оплачивать")
            return
        }

        val totalPrice = basket.sumOf { it.price }
        println("К оплате: $totalPrice ₽")

        while (true) {
            println("Вы согласны оплатить? (1 - да | 2 - нет)")
            when (readLine()) {
                "1" -> {
                    saveReceipt(basket, totalPrice)
                    println("Оплата прошла успешно! Чек сохранён в check_products.txt")
                    return
                }
                "2" -> {
                    println("Оплата отменена")
                    return
                }
                else -> println("Неправильный ввод")
            }
        }
    }

    private fun saveReceipt(basket: List<Product>, totalPrice: Double) {
        val file = File("check_products.txt")

        val receipt = buildString {
            append("========= Ваш чек =========\n")
            basket.forEach { product ->
                append("${product.name} - ${product.price} ₽\n")
            }
            append("Итого к оплате: $totalPrice ₽\n")
        }
        file.writeText(receipt)
    }
}