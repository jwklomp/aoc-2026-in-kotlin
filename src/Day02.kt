fun main() {
    val sequence = "roygbv".chunked(1)

    fun calculateDistance(
        start: String,
        end: String,
    ): Int {
        val startIndex = sequence.indexOf(start)
        val endIndex = sequence.indexOf(end)
        return (endIndex - startIndex - 1 + sequence.size) % sequence.size + 1
    }

    fun part1(input: List<String>): Int =
        (listOf("r") + input.first().chunked(1))
            .windowed(2)
            .sumOf { calculateDistance(it[0], it[1]) }

    fun part2(input: List<String>): Int? {
        val letters = input.first().chunked(1)
        val distinctLetters = letters.distinct()
        val repeatedLetterScore = (letters.size - distinctLetters.size) * sequence.size

        return distinctLetters
            .uniquePermutations()
            .maxOfOrNull { permutation ->
                (listOf("r") + permutation)
                    .windowed(2)
                    .sumOf { calculateDistance(it[0], it[1]) } + repeatedLetterScore
            }
    }

    readInput("Day02").let { part1(it).println() }

    readInput("Day02").let { part2(it).println() }
}
