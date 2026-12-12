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
        input.first().toCharArray()
            .map { waypointValues.getValue(it) }
            .forEach {
                result += calcDistance(currentValue, it)
                currentValue = it
            }
        println(result)
    }

    override fun part2(input: List<String>) {
        val counts: MutableMap<Int, Int> = input.first()
            .map { waypointValues.getValue(it) }
            .groupingBy { it }.eachCountTo(mutableMapOf())

        var current = 1
        var result = 0
        var remaining = getRemaining(counts)
        while (remaining.isNotEmpty()) {
            var usedCharIndex = 0
            var maxDistance = 0
            remaining.forEach {
                val distance = calcDistance(current, it)
                if (maxDistance < distance) {
                    usedCharIndex = it
                    maxDistance = distance
                }
            }

            current = usedCharIndex
            result += maxDistance
            counts[usedCharIndex] = counts.getValue(usedCharIndex) - 1

            remaining = getRemaining(counts)
        }
        println(result)
    }

    /**
     * (current + x) mod 6 = next
     * x = (next - current) mod 6
     */
    private fun calcDistance(current: Int, next: Int): Int {
        return if (next == current) {
            6
        } else {
            (next - current).mod(6)
        }
    }

    private fun getRemaining(counts: Map<Int, Int>): List<Int> {
        return counts.entries.filter { it.value > 0 }.map { it.key }.toList()
    }

}

fun main() = Day02().run()
