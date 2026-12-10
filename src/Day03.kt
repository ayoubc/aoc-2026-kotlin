import kotlin.math.max

fun main() {
    val day = "Day03"

    fun getTreeCoords(grid: List<String>): Set<Pair<Int, Int>> =
        grid.flatMapIndexed { row, line ->
            line.mapIndexedNotNull { col, ch ->
                if (ch == '#') row to col else null
            }
        }.toSet()

    fun part1(input: List<String>): Int {
        val dx = listOf<Int>(1, 0, 1)
        val dy = listOf<Int>(0, 1, 1)
        val coords = getTreeCoords(input)
        val maxLen = max(input.size, input[0].length)

        var count = 0
        for (pair in coords) {
            for (len in 1 .. maxLen) {
                var ok = true
                for (k in 0 until dx.size) {
                    ok = ok && coords.contains(Pair(pair.first + len * dx[k], pair.second + len * dy[k]))
                }
                if (ok) count++
            }
        }
        return count
    }

    fun part2(input: List<String>): Int {
        val dx = listOf<Int>(1,-1,-1,-1)
        val dy = listOf<Int>(1,1,1,1)
        val set = getTreeCoords(input)
        val coords = set.toList()


        var count = part1(input)
        for (i in 0 until coords.size) {
            for (j in i+1 until coords.size) {
                var x = coords[j].first - coords[i].first
                var y = coords[j].second - coords[i].second
                if (x > 0 && y > 0) {
                    var p = coords[i].copy()
                    var ok = true
                    for (k in 0 until dx.size) {
                        val X = x * dx[k]
                        val Y = y * dy[k]
                        p = Pair(p.first + X, p.second + Y)
                        ok = ok && set.contains(p)
                        x = Y
                        y = X
                    }
                    if (ok) count++
                }
            }
        }
        return count
    }
    /**
     p1, p2
     x = p2.x - p1.x
     y = p2.y - p1.y

     next point ==> (2, 4) -> (-4, 2) -> (-2, -4) -> (4, 2)
     + 2 + (-4) + (-2) + 4 = x - y - x + y
     + 4 + 2 + (-4) + 2 = y + x - y - x
     dx = {1,-1,-1,-1}
     dy = {1,1,1,1}
     */



    val input = readInput(day)
    part1(input).println() // 364
    part2(input).println() // 1594
}
