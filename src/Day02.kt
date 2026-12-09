
fun main() {
    val day = "Day02"
    val pattern = "roygbv"
    fun getDist(a: Char, b: Char, pattern: String): Int {
        val s = pattern.indexOf(a)
        val e = pattern.indexOf(b)
        return (e - s - 1).mod(pattern.length) + 1
    }
    fun solve(input: String): Long {
        val program = input.toCharArray()
        var prev = 'r'
        var res = 0L
        for (c in program) {
            res += getDist(prev, c, pattern)
            prev = c
        }
        return res
    }
    fun part1(input: List<String>): Long {
        return solve(input[0])
    }

    fun part2(input: List<String>): Long {
        val program = input[0]
        val occurence = program.groupingBy { it }.eachCount().toMutableMap()
        var newProgram = ""
        var prev = 'r'
        while (occurence.isNotEmpty()) {
            var from = prev

            val best = pattern
                .filter { it in occurence }
                .maxBy { c -> getDist(from, c, pattern) }

            newProgram += best
            prev = best
            occurence.put(best, occurence.getOrDefault(best, 0) - 1)
            if (occurence.get(best) == 0) {
                occurence.remove(best)
            }
        }
        return solve(newProgram)
    }

    val input = readInput(day)
    part1(input).println() // 3411
    part2(input).println() // 5623
}
