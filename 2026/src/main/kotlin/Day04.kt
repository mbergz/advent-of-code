import kotlin.math.ceil

typealias CharPositionMap = MutableMap<Char, MutableList<Int>>

class Day04 : PuzzleRunner() {
    val empty = '_'

    val barcodeColors = setOf(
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

    override fun part2(input: List<String>) {
        val posMap: CharPositionMap = mutableMapOf()
        for ((index, char) in input.joinToString("").withIndex()) {
            if (barcodeColors.contains(char)) {
                posMap.getOrPut(char) { mutableListOf() }.add(index)
            }
        }
        var idx = 6
        while (true) {
            if (checkIfMatchPart2(idx, posMap)) {
                println(idx)
                break
            }
            idx++
        }
    }

    private fun checkIfMatchPart2(idx: Int, posMap: CharPositionMap): Boolean {
        val testArr = Array<Char>(idx) { empty }

        for (bc in barcodeColors) {
            for (wpPos in posMap[bc]!!) {
                val x = wpPos % idx
                if (testArr[x] != empty && testArr[x] != bc) {
                    return false
                } else {
                    testArr[x] = bc
                }
            }
        }
        return true
    }

    private fun calculateMinInstructions(line: String): Int {
        var idx = 0
        val combinations = ArrayDeque<String>()

        if (line[0] == '?') {
            barcodeColors.forEach { wChar ->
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
                if (checkIfMatchPart1(line, test)) {
                    return next.length
                }
                if (line[idx] == '?') {
                    barcodeColors.forEach { wChar ->
                        combinations.add(next + wChar)
                    }
                } else {
                    combinations.add(next + line[idx])
                }
            }
        }
        return 0
    }

    private fun checkIfMatchPart1(actual: String, test: String): Boolean {
        for (i in actual.indices) {
            if (actual[i] == '?') continue
            if (actual[i] != test[i]) return false
        }
        return true
    }

}

fun main() = Day04().run()
