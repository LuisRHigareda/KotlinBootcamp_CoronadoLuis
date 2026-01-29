fun main() {
    // 1) Lambda: 1..12
    val rollDice = { (1..12).random() }
    println("rollDice() = ${rollDice()}")

    // 2) Lambda con argumento: lados, devuelve 0 si sides == 0
    val rollDiceWithSides: (Int) -> Int = { sides ->
        if (sides == 0) 0 else (1..sides).random()
    }
    println("rollDiceWithSides(12) = ${rollDiceWithSides(12)}")
    println("rollDiceWithSides(0) = ${rollDiceWithSides(0)}")

    // 3) rollDice2 con function type notation
    val rollDice2: (Int) -> Int = { sides ->
        if (sides == 0) 0 else (1..sides).random()
    }

    // 4) gamePlay recibe la función y la ejecuta
    fun gamePlay(roll: (Int) -> Int, sides: Int) {
        val result = roll(sides)
        println("Dice roll = $result")
    }

    // 5) Pasar rollDice2 a gamePlay
    gamePlay(rollDice2, 12)
    gamePlay(rollDice2, 12)
    gamePlay(rollDice2, 0)
}
