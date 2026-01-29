fun main() {
    print("How are you feeling today? (happy/sad/grumpy/etc): ")
    val mood = readLine()!!  // hint: !!

    println(whatShouldIDoToday(mood))
    println(whatShouldIDoToday(mood, weather = "rainy", temperature = 0))
    println(whatShouldIDoToday(mood, weather = "sunny", temperature = 40))
    println(whatShouldIDoToday(mood, weather = "cloudy", temperature = 18))
}

fun isWalkMood(mood: String, weather: String, temperature: Int) =
    mood == "happy" && weather == "sunny" && temperature > 20

fun isMovieMood(mood: String, weather: String) =
    mood == "happy" && weather == "rainy"

fun isIceCreamMood(mood: String, weather: String) =
    mood == "sad" && weather == "sunny"

fun isStayInBedMood(mood: String, weather: String, temperature: Int) =
    mood == "sad" && weather == "rainy" && temperature == 0

fun isSwimmingWeather(temperature: Int) =
    temperature > 35

fun isHotChocolateWeather(weather: String, temperature: Int) =
    weather == "rainy" && temperature < 15

fun whatShouldIDoToday(
    mood: String,
    weather: String = "sunny",
    temperature: Int = 24
): String =
    when {
        isWalkMood(mood, weather, temperature) -> "go for a walk"
        isMovieMood(mood, weather) -> "watch a movie"
        isIceCreamMood(mood, weather) -> "go get some ice cream"
        isStayInBedMood(mood, weather, temperature) -> "stay in bed"
        isSwimmingWeather(temperature) -> "go swimming"
        isHotChocolateWeather(weather, temperature) -> "make hot chocolate"
        else -> "Stay home and read."
    }
