class Day03 : PuzzleRunner() {
    data class Coord(val x: Int, val y: Int)
    data class SquareCoords(val square: Set<Coord>)

    override fun part1(input: List<String>) {
        val inputCharArray = input.map(String::toCharArray)
        val treeCoords = getTreeCoords(inputCharArray)

        val foundSquares = mutableSetOf<SquareCoords>()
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

    override fun part2(input: List<String>) {
        val inputCharArray = input.map(String::toCharArray)
        val treeCoords = getTreeCoords(inputCharArray)
        val treeCoordsList = treeCoords.toList()

        val foundSquares = mutableSetOf<SquareCoords>()
        for (i in treeCoordsList.indices) {
            for (j in i + 1 until treeCoordsList.size) {
                val first = treeCoordsList[i]
                val second = treeCoordsList[j]

                if (second.x >= first.x) { // only check right side
                    val deltaA = second.x - first.x
                    val deltaB = second.y - first.y

                    if (second.y >= first.y) { // below (or equal)
                        val thirdCorner = Coord(second.x - deltaB, second.y + deltaA)
                        if (thirdCorner !in treeCoords) {
                            continue
                        }
                        val fourthCorner = Coord(thirdCorner.x - deltaA, thirdCorner.y - deltaB)
                        if (fourthCorner !in treeCoords) {
                            continue
                        }
                        foundSquares.add(SquareCoords(setOf(first, second, thirdCorner, fourthCorner)))
                    }
                }
            }
        }
        println(foundSquares.size)
    }

    private fun getTreeCoords(inputCharArray: List<CharArray>): Set<Coord> {
        val treeCoords = mutableSetOf<Coord>()
        for ((rowIndex, row) in inputCharArray.withIndex()) {
            for ((colIndex, col) in row.withIndex()) {
                if (col == '#') {
                    treeCoords.add(Coord(colIndex, rowIndex))
                }
            }
        }
        return treeCoords
    }
}

fun main() = Day03().run()
