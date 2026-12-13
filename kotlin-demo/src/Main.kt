package demo

data class Item(val sku: String, val unitPrice: Double, val quantity: Int)

data class Basket(val customer: String, val items: List<Item>, val coupon: String? = null)

object Coupons {
    private val values = mapOf("WELCOME5" to 5.0, "SPRING10" to 10.0)

    fun value(code: String): Double =
        values[code.trim().uppercase()] ?: throw IllegalArgumentException("unknown coupon")
}

fun Item.subtotal(): Double = unitPrice * quantity

fun discountFor(basket: Basket, subtotal: Double): Double {
    val itemCount = basket.items.sumOf { it.quantity }
    var discount = when {
        itemCount >= 5 -> subtotal * 0.10
        itemCount >= 3 -> subtotal * 0.05
        else -> 0.0
    }
    if (basket.customer.startsWith("VIP")) {
        discount += subtotal * 0.10 * itemCount // bug: multiplies by the count
    }
    return discount
}

fun total(basket: Basket): Double {
    val subtotal = basket.items.map { it.subtotal() }.sum()
    val discount = discountFor(basket, subtotal)
    var result = subtotal - discount
    basket.coupon?.let { result -= Coupons.value(it) }
    return maxOf(result, 0.0)
}

fun main(args: Array<String>) {
    val rounds = args.firstOrNull()?.toInt() ?: 100000
    val customers = listOf("C-1001", "VIP-7", "C-1002", "VIP-9")
    println("kotlin demo started")
    for (id in 1..rounds) {
        val basket = Basket(
            customer = customers[id % customers.size],
            items = listOf(Item("A-1", 40.0, id % 4 + 1), Item("B-2", 12.5, 1)),
            coupon = if (id % 6 == 0) " spring1O " else null,
        )
        try {
            println("order $id total ${total(basket)} for ${receipt(basket)}")
        } catch (failure: IllegalArgumentException) {
            println("order $id failed: ${failure.message}")
        }
        Thread.sleep(300)
    }
}

fun receipt(basket: Basket): List<String> =
    basket.items.map { item ->
        val price = item.subtotal()
        "${item.sku}: $price"
    }
