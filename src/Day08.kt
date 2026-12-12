import kotlin.math.sqrt

fun main() {
    val day = "Day08"

    fun findStep(offsetFromSeed: Long): Long {
        val approx = ((-1.0 + sqrt(1.0 + 8.0 * offsetFromSeed.toDouble())) / 2.0).toLong() + 1L
        return ((approx - 1L)..(approx + 1L)).first { k ->
            k >= 1L && (k - 1L) * k / 2L <= offsetFromSeed && offsetFromSeed < k * (k + 1L) / 2L
        }
    }

    fun charAt(index: Long, seed: String): Char {
        val seedLen = seed.length.toLong()
        if (index < seedLen) return seed[index.toInt()]

        val offsetFromSeed = index - seedLen
        val k = findStep(offsetFromSeed)
        val localOffset = offsetFromSeed - (k - 1L) * k / 2L
        val sourceIndex = (k - 1L) + (k - 1L - localOffset)

        return charAt(sourceIndex, seed)
    }

    fun generate(seed: String, start: Long, length: Int): String =
        (0 until length)
        .map { offset -> charAt(start - 1L + offset, seed) }
        .joinToString("")

    fun part1(input: List<String>): String {
        var seed = input[0].split(": ")[1]
        var start = input[1].split(": ")[1].toLong()
        var length = input[2].split(": ")[1].toInt()
        return generate(seed, start, length)
    }

    fun part2(input: List<String>): String {
        var seed = input[0].split(": ")[1]
        var start = input[1].split(": ")[1].toLong() + 100000000000000L
        var length = input[2].split(": ")[1].toInt()
        return generate(seed, start, length)
    }


    val input = readInput(day)
    part1(input).println() // dqgcpfcbfqgcbvdq
    part2(input).println() // pfvdqgbcpfvdqqfb
}
