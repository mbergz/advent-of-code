class Day02 : PuzzleRunner() {
    val waypointValues = mapOf(
        'r' to 1,
        'o' to 2,
        'y' to 3,
        'g' to 4,
        'b' to 5,
        'v' to 6,
    )

    override fun part1(input: List<String>) {
        var currentValue = 1
        var result = 0
        input.first().toCharArray().forEach {
            val nextValue = waypointValues.getValue(it)
            if (nextValue < currentValue) {
                result += (6 - currentValue) + nextValue
            } else if (nextValue > currentValue) {
                result += nextValue - currentValue
            } else {
                result += 6
            }
            currentValue = nextValue
        }
        println(result)
    }

}

fun main() = Day02().run()
