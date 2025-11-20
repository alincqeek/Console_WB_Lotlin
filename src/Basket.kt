import models.Category
import models.Product
import java.io.File
import kotlin.io.println

class Basket {
    fun start_basket():  MutableList<Product>{
        val type = choice() ?: return mutableListOf()

        val category = when(type) {
            "1" -> Category.ELECTRONIC
            "2" -> Category.FOOD
            "3" -> Category.COSMETICS
            "4" -> Category.CLOTHING
            else -> return mutableListOf()
        }
        val data = File("data.txt").readLines().filter { it.startsWith(type) }.mapNotNull { line ->
            val parts = line.split(" ", limit = 3)
            val name = parts[1]
            val price = parts[2].toDoubleOrNull() ?: return@mapNotNull null
            Product(category, name, price)
        }


        for (i in 0 until data.size) {
            println("[Номер товара ${i}] ${data[i].name} - ${data[i].price}")
        }

        val user = mutableListOf<Product>()

        while (true) {
            println("Чтобы положить товар в корзину введите номер товара (чтобы выйти введите 100): ")
            val input = readLine()

            if (input == "100") {
                break
            }
            val index = input?.toIntOrNull()
            if (index == null) {
                println("Введите корректное число!")
                continue
            }
            if (index in 1..data.size) {
                user.add(data[index])
                println("${data[index].name} добавлен в корзину")
            } else {
                println("Неверный номер товара")
            }
        }
        return user
    }


    fun choice(): String? {
        while (true) {
            println("Выберете категорию продуктов")
            println("1 - Электроника")
            println("2 - Еда")
            println("3 - Косметика")
            println("4 - Одежда")
            println("5 - Выход")
            val type = readLine()
            return when(type) {
                "1","2","3","4" -> type
                "5" -> null
                else -> {
                    println("Нет такой категории")
                    continue
                }
            }
        }
    }
}