class Spice(
    val name: String,
    val spiciness: String = "mild"
) {
    val heat: Int
        get() = when (spiciness.lowercase()) {
            "mild" -> 5
            "medium" -> 6
            "spicy" -> 7
            "very spicy" -> 8
            "extremely spicy" -> 10
            else -> 0
        }

    init {
        println("Spice created -> name: $name, spiciness: $spiciness, heat: $heat")
    }
}

fun makeSalt(): Spice = Spice("salt", "mild")

fun main() {
    // Lista de objetos Spice (ya no Strings)
    val spices = listOf(
        Spice("curry", "mild"),
        Spice("pepper", "medium"),
        Spice("cayenne", "spicy"),
        Spice("ginger", "mild"),
        Spice("red curry", "medium"),
        Spice("green curry", "mild"),
        Spice("red pepper", "spicy"),
        makeSalt()
    )

    // Spicy o menos (heat <= 7) usando filter y heat
    val spicyOrLess = spices.filter { it.heat <= 7 }
    println("\nSpicy or less (heat <= 7):")
    spicyOrLess.forEach { println("${it.name} (${it.spiciness}) -> heat ${it.heat}") }
}
