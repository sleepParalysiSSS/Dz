import java.util.Scanner
import kotlin.random.Random

fun main() {
    val scanner = Scanner(System.`in`)
    var playAgain = "Y"

    while (playAgain == "Y" || playAgain == "y") {
        println("=== УГАДАЙ ЧИСЛО ===")
        println("Выберите уровень сложности:")
        println("1 - Легкий (от 0 до 10, 3 попытки)")
        println("2 - Средний (от 0 до 100, 5 попыток)")
        println("3 - Сложный (от 0 до 1000, 7 попыток)")
        println("4 - Свои настройки")
        print("Ваш выбор: ")

        val difficulty = scanner.nextInt()

        var min = 0
        var max = 10
        var attempts = 3

        if (difficulty == 1) {
            min = 0
            max = 10
            attempts = 3
        } else if (difficulty == 2) {
            min = 0
            max = 100
            attempts = 5
        } else if (difficulty == 3) {
            min = 0
            max = 1000
            attempts = 7
        } else if (difficulty == 4) {
            print("Введите минимальное число: ")
            min = scanner.nextInt()
            print("Введите максимальное число: ")
            max = scanner.nextInt()
            print("Введите количество попыток: ")
            attempts = scanner.nextInt()
        } else {
            println("Неверный выбор, запускаю легкий уровень.")
        }

        val secretNumber = Random.nextInt(min, max + 1)
        var isWin = false

        println("Загаданное число от $min до $max. У вас $attempts попыток.")

        for (i in 1..attempts) {
            print("Попытка $i. Введите число: ")
            val guess = scanner.nextInt()

            if (guess == secretNumber) {
                println("Поздравляю! Вы угадали число с $i попытки!")
                isWin = true
                break
            } else if (guess < secretNumber) {
                println("Загаданное число больше.")
            } else {
                println("Загаданное число меньше.")
            }
        }

        if (!isWin) {
            println("Вы проиграли! Загаданное число было: $secretNumber")
        }

        print("Повторить игру еще раз? (Y - да / N - нет): ")
        playAgain = scanner.next()
        println()
    }

    println("Спасибо за игру!")
}
