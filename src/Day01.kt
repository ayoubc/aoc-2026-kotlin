
fun main() {
    val day = "Day01"
    fun part1(input: List<String>, isPart2: Boolean = false): Long {
        return input
            .map { it.toInt() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .let { entries ->
                if (isPart2) entries.takeLast(3) else entries.take(3)
            }
            .take(3)
            .fold(1L) { acc, entry -> acc * entry.key }
    }

    fun part2(input: List<String>): Long {
        return part1(input, true)
    }

    val input = readInput(day)
    part1(input).println()
    part2(input).println()
}
