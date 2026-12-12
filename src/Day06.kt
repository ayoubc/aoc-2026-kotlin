import kotlin.math.max

fun main() {
    val day = "Day06"
    var isPart2 = false
    var N = 2027
    fun parseGraph(input: List<String>): Map<Int, Set<Int>> =
        input.flatMap { line ->
                val (fromStr, toListStr) = line.split("-")
                val from = fromStr.toInt()
                toListStr.split(",")
                    .map { it.toInt() }
                    .flatMap { to -> listOf(from to to, to to from) }
            }
            .groupBy(keySelector = { it.first }, valueTransform = { it.second })
            .mapValues { (_, neighbors) -> neighbors.toSet() }


    fun bfs(start: Int, end: Int, graph: Map<Int, Set<Int>>): Int {
        var res = 0
        var q = ArrayDeque<Pair<Int, Int>>()
        q.add(Pair(start, 0))
        var seen = mutableSetOf<Int>()
        while (q.isNotEmpty()) {
            val curr = q.removeFirst()
            if (curr.first == end) {
                res = curr.second
                break
            }
            for (neighbor in graph[curr.first]!!) {
                if (neighbor !in seen) {
                    seen.add(neighbor)
                    q.add(Pair(neighbor, curr.second + 1))
                }
            }
        }
        return res
    }

    fun part1(input: List<String>): Int {
        var graph = parseGraph(input)
        var corners = graph.keys.filter {graph[it]?.size == 2}
        val allNodes: List<Int> = graph.flatMap { (node, neighbors) ->
            neighbors + node
        }
        var middle = -1

        for (b in allNodes) {
            var set = mutableSetOf<Int>()
            for (c in corners) {
                var d = bfs(c, b, graph)
                set.add(d)
            }
            if (set.size == 1) {
                println(set)
                middle = b
                break
            }
        }

        return middle
    }

    fun part2(input: List<String>): Long {
        return 0
    }


    val input = readInput(day)
    part1(input).println() // 538
    part2(input).println() // ?
}
