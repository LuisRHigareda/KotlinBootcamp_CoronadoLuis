fun main() {
    val trout = "trout"
    val haddock = "haddock"
    val snapper = "snapper"

    val likesTrout = true
    val likesHaddock = false
    val likesSnapper = true

    println("Do I like to eat $trout? ${if (likesTrout) "Yes" else "No"}")
    println("Do I like to eat $haddock? ${if (likesHaddock) "Yes" else "No"}")
    println("Do I like to eat $snapper? ${if (likesSnapper) "Yes" else "No"}")

    fun checkFishName(fishName: String) {
        when (fishName.length) {
            0 -> println("Error: fish name cannot be empty")
            in 3..12 -> println("Good fish name")
            else -> println("OK fish name")
        }
    }

    checkFishName(trout)
    checkFishName("")
    checkFishName("ab")
    checkFishName("thisfishnameistoolong")
}
