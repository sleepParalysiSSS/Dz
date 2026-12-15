class Box<T, U, V>(
    val first: T,
    val second: U,
    val third: V
)

fun main() {
    val box1 = Box<String, Int, Float>("1ая Коробка", 10, 2.5f)
    val box2 = Box<String, Int, Float>("2ая Коробка", 25, 4.0f)
    val box3 = Box<String, Int, Float>("3ья Коробка", 15, 3.5f)

    val boxes = listOf(box1, box2, box3)

    var sum = 0.0f
    for (box in boxes) {
        sum += box.second + box.third
    }

    println("Сумма всех чисел: $sum")
}
