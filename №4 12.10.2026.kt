import java.util.Scanner

data class Book(
    var title: String = "",
    var author: String = "",
    var rating: Double = 0.0
)

fun main() {
    val scanner = Scanner(System.`in`)
    val library: MutableList<Book> = ArrayList()
    val bookIndex: HashMap<String, Book> = HashMap()

    val startBook1 = Book().apply {
        title = "Мастер и Маргарита"
        author = "М.Булгаков"
        rating = 4.9
    }.also {
        library.add(it)
        bookIndex[it.title.lowercase()] = it
    }

    val startBook2 = Book().apply {
        title = "Преступление и наказание"
        author = "Ф.Достоевский"
        rating = 4.7
    }.also {
        library.add(it)
        bookIndex[it.title.lowercase()] = it
    }

    var isRunning = true

    while (isRunning) {
        println("\n=== БИБЛИОТЕКА ===")
        println("1 - Добавить книгу")
        println("2 - Удалить книгу")
        println("3 - Найти книгу по названию")
        println("4 - Показать весь каталог")
        println("5 - Средний рейтинг всех книг")
        println("0 - Выход")
        print("Выберите действие: ")

        val choice = scanner.nextLine()

        if (choice == "1") {
            print("Введите название книги: ")
            val inputTitle = scanner.nextLine()
            print("Введите автора: ")
            val inputAuthor = scanner.nextLine()
            print("Введите рейтинг (от 0.0 до 5.0): ")
            val inputRating = scanner.nextLine().toDoubleOrNull() ?: 0.0

            val newBook = Book().apply {
                title = inputTitle
                author = inputAuthor
                rating = if (inputRating in 0.0..5.0) inputRating else 0.0
            }.also { book ->
                library.add(book)
                bookIndex[book.title.lowercase()] = book
                println("Книга '${book.title}' добавлена в каталог")
            }

        } else if (choice == "2") {
            print("Введите название книги для удаления: ")
            val deleteTitle = scanner.nextLine()

            val bookToRemove = library.find { it.title.equals(deleteTitle, ignoreCase = true) }

            if (bookToRemove != null) {
                bookToRemove.let { book ->
                    library.remove(book)
                    bookIndex.remove(book.title.lowercase())
                }.also {
                    println("Книга '${bookToRemove.title}' удалена из библиотеки.")
                }
            } else {
                println("Книга не найдена.")
            }

        } else if (choice == "3") {
            print("Введите название (или часть названия) для поиска: ")
            val query = scanner.nextLine()

            val exactBook = bookIndex[query.lowercase()]
            if (exactBook != null) {
                println("Найдено совпадение: ${exactBook.title} — ${exactBook.author} (Рейтинг: ${exactBook.rating})")
            }

            val foundBooks = library.filter { it.title.contains(query, ignoreCase = true) }
            if (foundBooks.isNotEmpty()) {
                println("Результаты поиска по каталогу (${foundBooks.size} шт.):")
                for (book in foundBooks) {
                    println("- «${book.title}», автор: ${book.author}, рейтинг: ${book.rating}")
                }
            } else {
                println("По вашему запросу ничего не найдено.")
            }

        } else if (choice == "4") {
            library.run {
                if (isEmpty()) {
                    println("Каталог пока пуст.")
                } else {
                    println("\n--- КАТАЛОГ КНИГ (Всего: $size) ---")
                    for (book in this) {
                        println("Название: ${book.title} | Автор: ${book.author} | Рейтинг: ${book.rating}")
                    }
                }
            }

        } else if (choice == "5") {
            with(library) {
                if (isEmpty()) {
                    println("Невозможно посчитать рейтинг: библиотека пуста.")
                } else {
                    var sum = 0.0
                    for (book in this) {
                        sum += book.rating
                    }
                    val average = sum / size
                    println("Средний рейтинг всех книг ($size шт.): $average")
                }
            }

        } else if (choice == "0") {
            println("Выход из программы")
            isRunning = false
        } else {
            println("Неизвестная команда, попробуйте снова.")
        }
    }
}
