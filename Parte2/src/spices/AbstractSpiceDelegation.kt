package spices

fun main() {
    val curry = Curry("spicy")
    println("Curry color: ${curry.color} (rgb=${curry.color.rgb})")
    curry.prepareSpice()
}

enum class Color(val rgb: Int) {
    RED(0xFF0000),
    GREEN(0x00FF00),
    BLUE(0x0000FF),
    YELLOW(0xFFFF00)
}

interface SpiceColor {
    val color: Color
}

object YellowSpiceColor : SpiceColor {
    override val color: Color = Color.YELLOW
}

interface Grinder {
    fun grind()
}

sealed class Spice(
    val name: String,
    val spiciness: String = "mild",
    spiceColor: SpiceColor
) : SpiceColor by spiceColor {

    val heat: Int
        get() = when (spiciness.lowercase()) {
            "mild" -> 5
            "medium" -> 6
            "spicy" -> 7
            "very spicy" -> 8
            "extremely spicy" -> 10
            else -> 0
        }

    abstract fun prepareSpice()
}

class Curry(
    spiciness: String,
    spiceColor: SpiceColor = YellowSpiceColor
) : Spice("curry", spiciness, spiceColor), Grinder {

    override fun grind() = println("Grinding $name into powder...")
    override fun prepareSpice() = grind()
}
