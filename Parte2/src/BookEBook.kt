open class Book(val title: String, val author: String) {
    private var currentPage: Int = 0

    open fun readPage() {
        currentPage += 1
    }

    fun getCurrentPage(): Int = currentPage
}

class EBook(title: String, author: String, val format: String = "text") : Book(title, author) {
    private var wordCount: Int = 0

    override fun readPage() {
        wordCount += 250
    }

    fun getWordCount(): Int = wordCount
}

fun main() {
    val book = Book("Clean Code", "Robert C. Martin")
    book.readPage()
    book.readPage()
    println("Book: ${book.title} by ${book.author} -> currentPage = ${book.getCurrentPage()}")

    val ebook = EBook("Kotlin in Action", "Dmitry Jemerov", "epub")
    ebook.readPage()
    ebook.readPage()
    println("EBook: ${ebook.title} by ${ebook.author} (${ebook.format}) -> wordCount = ${ebook.getWordCount()}")
}
