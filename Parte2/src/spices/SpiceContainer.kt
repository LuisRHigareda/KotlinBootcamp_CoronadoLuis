package spices

data class SpiceContainer(val spice: Spice) {
    val label: String
        get() = spice.name
}

fun main() {
    val containers = listOf(
        SpiceContainer(Curry("mild")),
        SpiceContainer(Curry("spicy")),
        SpiceContainer(Curry("extremely spicy"))
    )

    containers.forEach { println(it.label) }
}
