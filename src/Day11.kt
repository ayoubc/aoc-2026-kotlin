
enum class Op {
    ADD_ACC, // acc = acc + X
    SUB_FROM // acc = X - acc
}

enum class Cmp {
    LT, // acc < Y
    GT  // acc > Y
}

data class Condition(val cmp: Cmp, val threshold: Long) {
    fun matches(acc: Long): Boolean = when (cmp) {
        Cmp.LT -> acc < threshold
        Cmp.GT -> acc > threshold
    }
}

data class Instruction(
    val op: Op,
    val operand: Long,
    val condition: Condition?
) {
    fun apply(acc: Long): Long {
        if (condition != null && !condition.matches(acc)) return acc
        return when (op) {
            Op.ADD_ACC -> acc + operand
            Op.SUB_FROM -> operand - acc
        }
    }
}

fun main() {
    val day = "Day11"

    fun parseInstruction(line: String): Instruction {
        val tokens = line.trim().split(" ")
        val op = if (tokens[2] == "acc") Op.ADD_ACC else Op.SUB_FROM
        val operand = if (op == Op.ADD_ACC) tokens[4].toLong() else tokens[2].toLong()

        val ifIndex = tokens.indexOf("if")
        val condition = if (ifIndex != -1) {
            val cmp = if (tokens[ifIndex + 2] == "<") Cmp.LT else Cmp.GT
            val threshold = tokens[ifIndex + 3].toLong()
            Condition(cmp, threshold)
        } else {
            null
        }

        return Instruction(op, operand, condition)
    }

    fun parseProgram(lines: List<String>): List<Instruction> =
        lines.filter(String::isNotEmpty).map(::parseInstruction)


    fun solve(input: List<String>, initial: Long): Long =
        parseProgram(input).fold(initial) { acc, instruction -> instruction.apply(acc) }

    fun part1(input: List<String>): Long {
        return solve(input, 2026)
    }

    fun part2(input: List<String>): Int {
        return (0..1000000).map { solve(input, it.toLong()) }.filter { it == 2026L }.count()
    }


    val input = readInput(day)
    part1(input).println() // dqgcpfcbfqgcbvdq
    part2(input).println() // pfvdqgbcpfvdqqfb
}
