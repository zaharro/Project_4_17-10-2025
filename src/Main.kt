fun main() {

    do {
        menu()
    } while (!exit)
}


val library = Library()
var exit = false

fun addBook() {
    println("Добавление книги в библиотеку")
    println("Введите название книги: ")
    val title = readln()
    println("Введите автора: ")
    val author = readln()
    var rating: String
    do {
        println("Введите рейтинг [0-5]: ")
        rating = readln()
    } while ((!rating.matches(Regex("[0-5]"))))

    val book = Book(title, author, rating.toInt())
    library.addBook(book)
}

fun deleteBookByTitle() {
    println("Удаление книги из библиотеки")
    println("Введите название книги: ")
    val titleToDelete = readln()
    library.removeBook(titleToDelete)
    println("Нажмите любую клавишу для продолжения работы")
    readln()
}

fun searchByTitle() {
    println("Поиск книги по названию")
    println("Введите название книги: ")
    val titleToFind = readln()
    val foundBook = library.findBookByTitle(titleToFind)
    if (foundBook != null) {
        println("Найденная книга:")
        println("Название: ${foundBook.title}")
        println("Автор: ${foundBook.author}")
        println("Рейтинг: ${foundBook.rating}")
    } else println("Книга не найдена")
    println("Нажмите любую клавишу для продолжения работы")
    readln()
}

fun printMenu() {
    println("____________________________________________________")
    println("Выберите действие:")
    println("Добавление книги в библиотеку - 1")
    println("Удаление книги из библиотеки - 2")
    println("Поиск книги по названию - 3")
    println("Печать каталога всех книг - 4")
    println("Получение среднего рейтинга всех книг - 5")
    println("Выход из программы - 0")
}

fun menu() {
    var index: String
    do {
        printMenu()
        index = readln()
    } while ((!index.matches(Regex("[0-5]"))))

    when (index.toInt()) {
        0 -> {
            exit = true
        }

        1 -> {
            addBook()
        }

        2 -> {
            deleteBookByTitle()
        }

        3 -> {
            searchByTitle()
        }

        4 -> {
            library.printCatalog()
        }

        5 -> {
            library.getAverageRating()
        }

        else -> {
            println("Некорректный выбор действия")
        }
    }
}

