fun main() {
    // Task 1: Fish + aquariums (operator methods)
    val fishLeft = 2.plus(71).plus(233).minus(13)
    println("Fish left = $fishLeft") // 293

    val aquariumsNeeded = fishLeft.let { it.div(30).plus(if (it.rem(30) == 0) 0 else 1) }
    println("Aquariums needed = $aquariumsNeeded") // 10

    println("Bonus: 71, 233, 13, 293 are odd numbers (impares).")

    // Task 2: rainbowColor (var) and blackColor (val)
    var rainbowColor = "Azul"
    rainbowColor = "Rojo"
    println("rainbowColor = $rainbowColor")

    val blackColor = "Negro"
    println("blackColor = $blackColor")
    // blackColor = "Gris" // <- se descomenta para ver error

    // Task 3: nulls
    var rainbowColorNullable: String? = "Verde"
    rainbowColorNullable = null
    println("rainbowColorNullable = $rainbowColorNullable")

    val greenColor: String? = null
    val blueColor = null as String?
    println("greenColor = $greenColor, blueColor = $blueColor")

    // Task 4: lists with nulls + list is null
    val listA = listOf(null, null)
    val listB: List<String?> = listOf(null, null)
    println("listA = $listA")
    println("listB = $listB")

    val listC: List<String?>? = null
    println("listC = $listC")

    // Task 5: Elvis operator
    var nullTest: Int? = null
    println(nullTest?.plus(1) ?: 0) // 0

    nullTest = 5
    println(nullTest?.plus(1) ?: 0) // 6
}
