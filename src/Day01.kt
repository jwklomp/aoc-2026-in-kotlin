fun main() {
    fun part1(input: List<String>): Int =
        input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1) { acc, (number, _) -> acc * number }

    fun part2(input: List<String>): Int =
        input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .take(3)
            .fold(1) { acc, (number, _) -> acc * number }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
