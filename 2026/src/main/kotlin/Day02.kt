class Day02 : PuzzleRunner() {
    val waypointValues = mapOf(
        'r' to 1,
        'o' to 2,
        'y' to 3,
        'g' to 4,
        'b' to 5,
        'v' to 6,
    )

    /**
     * (currentValue + x) mod 6 = nextValue
     * x = (nextValue - currentValue) mod 6
     */
    override fun part1(input: List<String>) {
        var currentValue = 1
        var result = 0
        input.first().toCharArray().forEach {
            val nextValue = waypointValues.getValue(it)
            result += if (nextValue == currentValue) {
                6
            } else {
                (nextValue - currentValue).mod(6)
            }
            currentValue = nextValue
        }
        println(result)
    }

}

fun main() = Day02().run()
