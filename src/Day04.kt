
fun main() {
    val day = "Day04"

    fun isValid(str: String, len: Int): Boolean {
        var arr = str.toCharArray()
        for (i in 0 until str.length) {
            var j = i % len
            if (arr[j] != '?') {
                if (str[i] != '?' && str[i] != arr[j]) return false
            }
            else arr[j] = str[i]
        }
        return true
    }
    fun solve(str: String): Int {
        return IntRange(1, str.length).filter { isValid(str, it) }.min()
    }


    fun part1(input: List<String>): Int {
        return input.map { solve(it) }.sum()
    }

    fun part2(input: List<String>): Int {
        var oneLine = input.joinToString("")
        return solve(oneLine)
    }


    val input = readInput(day)
    part1(input).println() // 7971
    part2(input).println() // 1655
}
