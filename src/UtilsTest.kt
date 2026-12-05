fun main() {
    fun testTranspose() {
        val inputList = listOf(listOf(1, 2, 3), listOf(4, 5, 6), listOf(7, 8, 9))
        val expected = listOf(listOf(1, 4, 7), listOf(2, 5, 8), listOf(3, 6, 9))
        val transposed = transpose(inputList)
        check(transposed == expected)
        val doubleTransposed = transpose(transposed)
        check(doubleTransposed == inputList)
    }
    // 1 2 3
    // 4 5 6
    // 7 8 9

    // 1 4 7
    // 2 5 8
    // 3 6 9

    fun testGetAllSquares() {
        val grid = Grid2D(List(3) { y -> MutableList(4) { x -> y * 4 + x } })
        val squares = getAllSquares(grid)
        val expectedCorners =
            setOf(
                listOf(0, 1, 4, 5),
                listOf(1, 2, 5, 6),
                listOf(2, 3, 6, 7),
                listOf(4, 5, 8, 9),
                listOf(5, 6, 9, 10),
                listOf(6, 7, 10, 11),
                listOf(0, 2, 8, 10),
                listOf(1, 3, 9, 11),
            )
        check(squares.size == expectedCorners.size)
        check(
            squares
                .map {
                    listOf(it.topLeft.value, it.topRight.value, it.bottomLeft.value, it.bottomRight.value)
                }.toSet() == expectedCorners,
        )
        check(getAllSquares(Grid2D(listOf(mutableListOf(1, 2, 3)))).isEmpty())
        check(getAllSquares(Grid2D(listOf(mutableListOf(1), mutableListOf(2)))).isEmpty())
    }

    testTranspose()
    testGetAllSquares()
}
