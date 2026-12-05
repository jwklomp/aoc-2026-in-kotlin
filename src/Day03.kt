fun main() {
    fun makeGrid(input: List<String>): Grid2D<String> {
        val chunked = input.filterNot { it.isEmpty() }.map { it.chunked(1).toMutableList() }
        return Grid2D(chunked)
    }

    fun part1(input: List<String>): Int =
        getAllSquares(makeGrid(input))
            .filter { square ->
                square.topLeft.value == "#" &&
                    square.topRight.value == "#" &&
                    square.bottomLeft.value == "#" &&
                    square.bottomRight.value == "#"
            }.size

    fun part2(input: List<String>): Int = input.size

    readInput("Day03").let { part1(it).println() }

    // readInput("DayXX").let { part1(it).println() }
    // readInput("DayXX").let { part2(it).println() }
}
