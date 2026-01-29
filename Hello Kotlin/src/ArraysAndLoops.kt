fun main() {
    // Basic example
    val numbers = intArrayOf(11, 12, 13, 14, 15)
    val stringList = mutableListOf<String>()

    for (n in numbers) {
        stringList.add(n.toString())
    }

    println("numbers = ${numbers.joinToString()}")
    println("stringList = $stringList")

    // Challenge example: divisible by 7 between 0 and 100
    val divisibleBy7 = mutableListOf<Int>()
    for (i in 0..100) {
        if (i % 7 == 0) divisibleBy7.add(i)
    }

    println("Divisible by 7 (0..100) = $divisibleBy7")
}
