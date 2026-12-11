
sealed interface Button {
    data class Append(val digits: String) : Button
    data class Multiply(val factor: Long) : Button
    data class Divide(val divisor: Long) : Button
    data class ReplaceDigit(val from: Char, val to: Char) : Button
    data object Octal : Button
    data object Backspace : Button

    fun apply(current: Long): Long = when (this) {
        is Append -> current * 10L + digits.toLong()
        is Multiply -> current * factor
        is Divide -> current / divisor
        is ReplaceDigit -> current.toString().replace(from, to).toLong()
        is Octal -> current.toString(8).toLong()
        is Backspace -> current / 10
    }
}

fun parseButton(raw: String): Button {
    val token = raw.trim().removeSurrounding("[", "]")
    return when {
        token == "oct" -> Button.Octal
        token == "bksp" -> Button.Backspace
        token.startsWith("*") -> Button.Multiply(token.drop(1).toLong())
        token.startsWith("/") -> Button.Divide(token.drop(1).toLong())
        "->" in token -> {
            val (from, to) = token.split("->")
            Button.ReplaceDigit(from.first(), to.first())
        }
        else -> Button.Append(token)
    }
}

fun main() {
    val day = "Day05"
    var isPart2 = false
    var MAX_CLICKS = 3
    var MAX_NUM = 10000
    var all = mutableSetOf<Long>()

    fun solve(btns: List<Button>): Boolean {
        val q = ArrayDeque<Pair<Long, Int>>()
        q.addLast(Pair(0, 0))
        var seen = mutableSetOf<Long>()
        while (q.isNotEmpty()) {
            val cur = q.removeFirst()
            all.add(cur.first)
            for (i in 0 until btns.size) {
                var next = btns[i].apply(cur.first)
                if (isPart2 && next >= MAX_NUM) continue
                if (!isPart2 && cur.second + 1 > MAX_CLICKS) continue
                if (!seen.contains(next)) {
                    q.add(Pair(next, cur.second+1))
                    seen.add(next)
                }
            }
        }
        return false
    }


    fun part1(input: List<String>): Long {
        var buttons = input[0].split(" ").map { parseButton(it) }
        all = mutableSetOf()
        solve(buttons)
        return all.sum()
    }

    fun part2(input: List<String>): Long {
        var buttons = input[0].split(" ").map { parseButton(it) }
        all = mutableSetOf<Long>()
        isPart2 = true
        solve(buttons)
        return all.sum()
    }


    val input = readInput(day)
    part1(input).println() // 17847
    part2(input).println() // 44938430
}
