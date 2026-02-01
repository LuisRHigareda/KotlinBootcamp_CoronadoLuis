import kotlin.random.Random

class BookExt(var pages: Int = 100)

fun BookExt.weight(): Double = pages * 1.5

fun BookExt.tornPages(torn: Int) {
    pages = (pages - torn).coerceAtLeast(0)
}

class Puppy {
    fun playWithBook(book: BookExt) {
        val torn = Random.nextInt(1, 13) // 1..12 páginas
        book.tornPages(torn)
        println("Puppy tore $torn pages. Pages left: ${book.pages}")
    }
}

fun main() {
    val puppy = Puppy()
    val book = BookExt(pages = 50)

    println("Initial book weight: ${book.weight()} grams")

    while (book.pages > 0) {
        puppy.playWithBook(book)
    }

    println("No more pages left. Final book weight: ${book.weight()} grams")
}
