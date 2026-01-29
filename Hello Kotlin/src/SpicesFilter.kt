fun main() {
    val spices = listOf(
        "curry", "pepper", "cayenne", "ginger",
        "red curry", "green curry", "red pepper"
    )

    val curriesSorted = spices
        .filter { it.contains("curry") }
        .sortedBy { it.length }
    println("Curries sorted by length: $curriesSorted")

    val cAndE1 = spices.filter { it.startsWith('c') && it.endsWith('e') }
    println("Starts with c and ends with e (way 1): $cAndE1")

    val cAndE2 = spices
        .filter { it.startsWith("c") }
        .filter { it.endsWith("e") }
    println("Starts with c and ends with e (way 2): $cAndE2")

    val firstThreeC = spices
        .take(3)
        .filter { it.startsWith('c') }
    println("First 3 that start with c: $firstThreeC")
}
