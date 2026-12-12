class Day01 : PuzzleRunner() {
    override fun part1(input: List<String>) {
        val topNumbers = input.groupingBy { it }.eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .map { it.key.toInt() }
        println(topNumbers.reduce { acc, entry -> acc * entry })
    }

    override fun part2(input: List<String>) {
        val topNumbers = input.groupingBy { it }.eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .map { it.key.toInt() }
        println(topNumbers.reduce { acc, entry -> acc * entry })
    }
}

fun main() = Day01().run()
