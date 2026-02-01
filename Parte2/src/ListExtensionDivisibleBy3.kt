fun List<Int>.filterWithRule(rule: (Int) -> Int): List<Int> =
    this.filter { rule(it) == 0 }

fun List<Int>.divisibleBy3(): List<Int> =
    this.filterWithRule { it % 3 }

fun main() {
    val numbers = listOf(1,2,3,4,5,6,7,8,9,0)
    println(numbers.divisibleBy3()) // [3, 6, 9, 0]
}
