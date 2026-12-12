import kotlin.math.abs
import kotlin.math.min

data class Point(val x: Long, val y: Long) {
    operator fun plus(other: Point): Point = Point(x + other.x, y + other.y)
    fun between(other: Point): Point = Point(
        min(x, other.x) + abs(other.x - x) / 2,
        min(y, other.y) + abs(other.y - y) / 2
    )
    override fun toString(): String = "$x,$y"
}

private sealed interface Rule {
    val target: String

    data class Fixed(override val target: String, val pos: Point) : Rule
    data class Offset(override val target: String, val delta: Point, val source: String) : Rule
    data class Between(override val target: String, val first: String, val second: String) : Rule
}


fun main() {
    val day = "Day07"

    fun parseRule(line: String): Rule {
        val parts = line.split(" ")
        val target = parts[0]
        return when {
            "at" in parts -> {
                val (x, y) = parts[3].split(",").map(String::toLong)
                Rule.Fixed(target, Point(x, y))
            }
            "from" in parts -> {
                val (dx, dy) = parts[2].split(",").map(String::toLong)
                Rule.Offset(target, Point(dx, dy), parts.last())
            }
            else -> Rule.Between(target, parts[3], parts[5])
        }
    }

    fun parseGraph(rules: List<Rule>): Map<String, Point> {
        val known = mutableMapOf<String, Point>()

        val dependentsByDep = buildMap<String, MutableList<Rule>> {
            for (rule in rules) {
                when (rule) {
                    is Rule.Fixed -> Unit
                    is Rule.Offset -> getOrPut(rule.source) { mutableListOf() }.add(rule)
                    is Rule.Between -> {
                        getOrPut(rule.first) { mutableListOf() }.add(rule)
                        getOrPut(rule.second) { mutableListOf() }.add(rule)
                    }
                }
            }
        }

        fun dfs(node: String, point: Point) {
            if (node in known) return
            known[node] = point

            for (rule in dependentsByDep[node].orEmpty()) {
                if (rule.target in known) continue
                when (rule) {
                    is Rule.Fixed -> Unit
                    is Rule.Offset -> dfs(rule.target, point + rule.delta)
                    is Rule.Between -> {
                        val a = known[rule.first]
                        val b = known[rule.second]
                        if (a != null && b != null) {
                            dfs(rule.target, a.between(b))
                        }
                    }
                }
            }
        }

        rules.filterIsInstance<Rule.Fixed>().forEach { dfs(it.target, it.pos) }

        return known.toMap()
    }

    fun part1(input: List<String>): String {
        return parseGraph(input.map(::parseRule)).getValue("SHOVEL").toString()
    }

    fun part2(input: List<String>): String {
        return parseGraph(input.map(::parseRule)).getValue("X").toString()
    }


    val input = readInput(day)
    part1(input).println() // 13156,13841
    part2(input).println() // ?
}
