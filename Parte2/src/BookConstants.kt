const val MAX_BOOKS_BORROWED = 5  // top-level constant

class BookConst(val title: String) {

    fun canBorrow(borrowedBooks: Int): Boolean {
        return borrowedBooks < MAX_BOOKS_BORROWED
    }

    fun printUrl() {
        println("${BASE_URL}${title}.html")
    }

    companion object {
        private const val BASE_URL = "https://library.example.com/catalog/"
    }
}

fun main() {
    val book = BookConst("hamlet")

    println("Can borrow if borrowed 3? ${book.canBorrow(3)}")
    println("Can borrow if borrowed 5? ${book.canBorrow(5)}")

    book.printUrl()
}
