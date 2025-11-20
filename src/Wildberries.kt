import models.Product

class Wildberries {
    fun start() {
        val bas = Basket()
        val user = mutableListOf<Product>()

        while (true) {
            println("-------------------------")
            println(
                "1 - Выбрать товары\n" +
                        "2 - Посмотреть корзину\n" +
                        "3 - Оформить заказ\n" +
                        "4 - Выход"
            )

            when (readLine()) {
                "1" -> {
                    val selected = bas.start_basket()
                    user.addAll(selected)
                }
                "2" -> {
                    if (user.isEmpty()) {
                        println("Корзина пуста")
                    } else {
                        println("Ваша корзина:")
                        user.forEachIndexed { i, prod ->
                            println("${i + 1}. ${prod.name} - ${prod.price}₽")
                        }
                    }
                }
                "3" -> {
                    if (user.isEmpty()) {
                        println("Корзина пуста, нельзя оформить заказ")
                    } else {
                        println("Оформляем заказ...")
                        val b = Buy()
                        b.buy(user)
                    }
                }
                "4" -> {
                    println("Выход из магазина")
                    break
                }
                else -> println("Некорректный выбор")
            }
        }
    }
}