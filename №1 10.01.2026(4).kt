fun checkNumber(number: Int) {
    if (number >= 0) {
        println("Число положительное")
    } else {
        println("Число отрицательное")
    }
}

fun main() {
    checkNumber(10)
    checkNumber(-5) 
    checkNumber(0)
}
