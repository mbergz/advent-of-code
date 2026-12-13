class Day03 : PuzzleRunner() {
    data class Coord(val x: Int, val y: Int)
    data class SquareCoords(val square: Set<Coord>)

    override fun part1(input: List<String>) {
        val inputCharArray = input.map(String::toCharArray)

        val treeCoords = mutableSetOf<Coord>()
        for ((rowIndex, row) in inputCharArray.withIndex()) {
            for ((colIndex, col) in row.withIndex()) {
                if (col == '#') {
                    treeCoords.add(Coord(colIndex, rowIndex))
                }
            }
        }

        val foundSquares = mutableListOf<SquareCoords>()
        treeCoords.forEach {
            for (i in 1..inputCharArray[0].size) {
                val rightCoord = Coord(it.x + i, it.y)
                if (rightCoord !in treeCoords) {
                    continue
                }
                val belowCoord = Coord(it.x, it.y + i)
                if (belowCoord !in treeCoords) {
                    continue
                }
                val cornerCoord = Coord(it.x + i, it.y + i)
                if (cornerCoord !in treeCoords) {
                    continue
                }
                foundSquares.add(SquareCoords(setOf(it, rightCoord, belowCoord, cornerCoord)))
            }
        }
        
        println(foundSquares.size)
    }

}

fun main() = Day03().run()
