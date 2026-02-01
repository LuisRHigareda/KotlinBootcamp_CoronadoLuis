fun main() {
    // 1) Set de títulos
    val allBooks = setOf(
        "Hamlet",
        "Macbeth",
        "Othello",
        "Romeo and Juliet"
    )

    // 2) Map que asocia el set al autor
    val library = mapOf("William Shakespeare" to allBooks)

    // 3) any() para verificar si algún libro es Hamlet
    val hasHamlet = library.any { (_, books) -> books.contains("Hamlet") }
    println("Library has Hamlet? $hasHamlet")

    // 4) MutableMap con un título/autor
    val moreBooks = mutableMapOf(
        "The Hobbit" to "J.R.R. Tolkien"
    )

    // 5) getOrPut(): si no existe el título, lo agrega
    val author1 = moreBooks.getOrPut("Hamlet") { "William Shakespeare" }
    println("Author of Hamlet: $author1")

    // Probar con uno ya existente
    val author2 = moreBooks.getOrPut("The Hobbit") { "Someone Else" }
    println("Author of The Hobbit: $author2")

    println("moreBooks map: $moreBooks")
}
