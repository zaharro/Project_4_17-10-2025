/*Книга добавляется в коллекцию книг (используйте MutableList<Book>).*/

class Library {
    private val books: MutableList<Book> = mutableListOf()

    //При добавлении книги в коллекцию используйте scope-функцию apply для начальной настройки полей книги.
    fun addBook(book: Book) {
        book.apply {
            books.add(this)
        }
    }

    //Для удаления книги используйте scope-функцию let или also.
    fun removeBook(titleToDelete: String) {
        books.indexOfFirst { it.title == titleToDelete }
            //Returns index of the first element matching the given predicate, or -1 if the array does not contain such element.
            .let { index ->
                if (index != -1) {
                    books.removeAt(index)
                    println("Книга '$titleToDelete' удалена.")
                } else {
                    println("Книга '$titleToDelete' не найдена.")
                }
            }
        //books.removeIf { it.title == titleToDelete }
    }

    fun findBookByTitle(title: String): Book? {
        return books.find { it.title == title }
    }

    //При печати каталога используйте scope-функцию run.
    fun printCatalog() {
        println("Каталог книг:")
        println("-----------------------------------")
        run {

            books.forEach { book ->
                println("Название: ${book.title}")
                println("Автор: ${book.author}")
                println("Рейтинг: ${book.rating}")
                println("-----------------------------------")
                //books.forEach { println(it) }
            }
        }
        println("Нажмите любую клавишу для продолжения работы")
        readln()
    }

    //Среднее значение рейтинга получите с помощью scope-функции with.
    fun getAverageRating()/*: Double*/ {
        val averageRating =
            with(books) {
                if (isEmpty()) 0.0 else sumOf { it.rating }.toDouble() / size
            }
        println("Средний рейтинг всех книг: $averageRating")
        println("Нажмите любую клавишу для продолжения работы")
        readln()
    }
}
