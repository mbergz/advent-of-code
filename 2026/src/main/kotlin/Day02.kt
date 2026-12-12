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

    override fun part2(input: List<String>) {
        val counts: MutableMap<Int, Int> = input.first()
            .map { waypointValues.getValue(it) }
            .groupingBy { it }.eachCountTo(mutableMapOf())

        var current = 1
        var remaining = getRemaining(counts)
        var result = 0
        while (remaining.isNotEmpty()) {
            var usedCharIndex = 0
            var maxDistance = 0
            remaining.forEach {
                val distance = if (it == current) {
                    6
                } else {
                    (it - current).mod(6)
                }
                if (maxDistance < distance) {
                    usedCharIndex = it
                    maxDistance = distance
                }
            }

            current = usedCharIndex
            result += maxDistance
            counts[usedCharIndex] = counts[usedCharIndex]!! - 1

            remaining = getRemaining(counts)
        }
        println(result)
    }

    private fun getRemaining(counts: Map<Int, Int>): List<Int> {
        return counts.entries.filter { it.value > 0 }.map { it.key }.toList()
    }

}

fun main() = Day02().run()
