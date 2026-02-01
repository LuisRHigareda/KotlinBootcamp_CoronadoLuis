import kotlin.math.absoluteValue

enum class Direction6 {
    NORTH, SOUTH, EAST, WEST, START, END
}

class Location6(private val width: Int = 4, private val height: Int = 4) {
    private val map = Array(width) { arrayOfNulls<String>(height) }

    var x = 0
    var y = 0

    init {
        for (i in 0 until width) {
            for (j in 0 until height) {
                map[i][j] = "You are at ($i,$j)."
            }
        }
        map[0][0] = "You are at the start (0,0)."
        map[3][3] = "You see a mysterious treasure at (3,3)."
    }

    fun description(): String = map[x][y] ?: "Nothing here."

    fun updateLocation(direction: Direction6) {
        when (direction) {
            Direction6.NORTH -> y = (y - 1).absoluteValue.rem(height)
            Direction6.SOUTH -> y = (y + 1).rem(height)
            Direction6.EAST -> x = (x + 1).rem(width)
            Direction6.WEST -> x = (x - 1).absoluteValue.rem(width)
            else -> Unit
        }
    }
}

class Game6 {
    private val location = Location6()

    var path = mutableListOf(Direction6.START)

    private val north = { path.add(Direction6.NORTH); location.updateLocation(Direction6.NORTH); true }
    private val south = { path.add(Direction6.SOUTH); location.updateLocation(Direction6.SOUTH); true }
    private val east  = { path.add(Direction6.EAST);  location.updateLocation(Direction6.EAST);  true }
    private val west  = { path.add(Direction6.WEST);  location.updateLocation(Direction6.WEST);  true }

    private val end = {
        path.add(Direction6.END)
        println("Game Over: $path")
        path.clear()
        false
    }

    fun move(where: () -> Boolean): Boolean = where()

    fun makeMove(command: String?) {
        val keepPlaying = when (command?.lowercase()) {
            "n" -> move(north)
            "s" -> move(south)
            "e" -> move(east)
            "w" -> move(west)
            else -> move(end)
        }

        if (keepPlaying) {
            println(location.description())
        }
    }
}

fun main() {
    val game = Game6()
    println("Welcome! Use n/s/e/w to move. Anything else ends the game.")

    while (true) {
        print("Enter a direction: n/s/e/w: ")
        game.makeMove(readLine())
    }
}
