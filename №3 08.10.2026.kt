interface Printable {
    fun printInfo()
}

abstract class Person(
    val lastName: String,
    val firstName: String,
    val middleName: String,
    var age: Int
) : Printable {
    init {
        if (age < 0) {
            println("Предупреждение: возраст не может быть отрицательным!")
        }
    }
}

class Employee(
    lastName: String,
    firstName: String,
    middleName: String,
    val position: String,
    val email: String,
    val phone: String,
    var salary: Int,
    age: Int
) : Person(lastName, firstName, middleName, age) {

    constructor(
        lastName: String,
        firstName: String,
        middleName: String,
        position: String,
        email: String,
        phone: String,
        age: Int
    ) : this(lastName, firstName, middleName, position, email, phone, 0, age)

     override fun printInfo() {
        println("ФИО: $lastName $firstName $middleName")
        println("Должность: $position")
        println("Email: $email")
        println("Телефон: $phone")

        if (salary == 0) {
            println("Зарплата: не назначена")
        } else {
            println("Зарплата: $salary руб.")
        }

        println("Возраст: $age лет")
        println("------------------------------")
    }
}

fun main() {
    val employees: Array<Employee> = arrayOf(
        Employee("Иванов", "Иван", "Иванович", "Менеджер", "petrov@ya.ru", "+7 (999) 123-45-67", 60000, 35),
        Employee("Смирнова", "Елена", "Сергеевна", "Бухгалтер", "smirnova@ya.ru", "+7 (999) 234-56-78", 75000, 45),
        Employee("Кузнецов", "Дмитрий", "Олегович", "Разработчик", "kuznetsov@ya.ru", "+7 (800) 555-35-35", 120000, 42),
        Employee("Соколова", "Анна", "Викторовна", "Стажер", "sokolova@ya.ru", "+7 (999) 456-78-90", 24), // вторичный конструктор
        Employee("Морозов", "Игорь", "Николаевич", "Директор", "morozov@ya.ru", "+7 (999) 567-89-01", 150000, 51)
    )

    println("Сотрудники старше 40 лет:")
    println("==============================")

    for (employee in employees) {
        if (employee.age > 40) {
            employee.printInfo()
        }
    }
}
