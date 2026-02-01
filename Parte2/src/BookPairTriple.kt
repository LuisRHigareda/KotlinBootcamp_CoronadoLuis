class BookInfo(val title: String, val author: String, val year: Int) {

    fun titleAuthor(): Pair<String, String> = Pair(title, author)

    fun titleAuthorYear(): Triple<String, String, Int> = Triple(title, author, year)
}

fun main() {
    val book = BookInfo("Kotlin in Action", "Dmitry Jemerov", 2017)

    val (t, a) = book.titleAuthor()
    val (t2, a2, y2) = book.titleAuthorYear()

    println("Here is your book $t written by $a.")
    println("Here is your book $t2 written by $a2 in $y2.")
}
