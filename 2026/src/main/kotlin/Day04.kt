import kotlin.math.ceil

class Day04 : PuzzleRunner() {
    val waypointValues = setOf(
        'r',
        'o',
        'y',
        'g',
        'b',
        'v'
    )

    override fun part1(input: List<String>) {
        val result = input.sumOf(this::calculateMinInstructions)
        println(result)
    }

    private fun calculateMinInstructions(line: String): Int {
        var idx = 0
        val combinations = ArrayDeque<String>()

        if (line[0] == '?') {
            waypointValues.forEach { wChar ->
                combinations.add(wChar.toString())
            }
        } else {
            combinations.add(line[0].toString())
        }

        while (combinations.isNotEmpty()) {
            idx++
            combinations.indices.forEach { _ ->
                val next = combinations.removeFirst()
                val test = next.repeat(ceil((line.length.toDouble() / next.length)).toInt())
                if (checkIfMatch(line, test)) {
                    return next.length
                }
                if (line[idx] == '?') {
                    waypointValues.forEach { wChar ->
                        combinations.add(next + wChar)
                    }
                } else {
                    combinations.add(next + line[idx])
                }
            }
        }
        return 0
    }

    private fun checkIfMatch(actual: String, test: String): Boolean {
        for (i in actual.indices) {
            if (actual[i] == '?') continue
            if (actual[i] != test[i]) return false
        }
        return true
    }

}

fun main() = Day04().run()
