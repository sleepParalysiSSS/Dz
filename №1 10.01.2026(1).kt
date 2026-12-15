fun main() {
    // Int Double String
    val count: Int = 3
    val rating: Double = 4.8
    val category: String = "Зимняя одежда"

    // List<Int> и MutableList<Int>
    val prices: List<Int> = listOf(1500, 3200, 4900)
    val discounts: MutableList<Int> = mutableListOf(100, 250)
    discounts.add(500)

    // Set<String>
    val tags: Set<String> = setOf("Новинка", "Хит продаж", "Скидка")

    // Map<String List<Int>>
    val salesByRegion: Map<String, List<Int>> = mapOf(
        "Москва" to listOf(120, 145, 160),
        "СПБ" to listOf(80, 95, 110)
    )

    // Set<Map.Entry<String List<Int>>> и Map.Entry<String List<Int>>
    val allEntries: Set<Map.Entry<String, List<Int>>> = salesByRegion.entries
    val bestRegion: Map.Entry<String, List<Int>> = salesByRegion.maxBy { it.value.sum() }

    // (Int) -> Int 
    val addTax: (Int) -> Int = { price -> (price * 1.2).toInt() }
    val pricesWithTax: List<Int> = prices.map(addTax)

    println("Категория: $category (товаров: $count, рейтинг: $rating)")
    println("Теги: $tags")
    println("Скидки: $discounts")
    println("Цены с налогом: $pricesWithTax")
    println("Все записи словаря: $allEntries")
    println("Лидер продаж: ${bestRegion.key} -> ${bestRegion.value}")
}
