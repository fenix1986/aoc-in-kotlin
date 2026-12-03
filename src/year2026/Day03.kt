package year2026

import common.println
import common.readInput
import kotlin.math.abs

fun main() {
    val board = readInput(2026, "Day03")
    val points = mutableListOf<Pair<Int, Int>>()

    for (y in board.indices) {
        for (x in board[y].indices) {
            if (board[y][x] == '#') points.add(x to y)
        }
    }

    fun find(x: Int, y: Int): Boolean =
        y in board.indices && x in board[y].indices && board[y][x] == '#'

    var result = 0L
    var result2 = 0L
    for (i in points.indices) {
        val (px, py) = points[i]
        for (j in i + 1 until points.size) {
            val (qx, qy) = points[j]
            if (py == qy) {
                val side = abs(px - qx)
                if (find(px, py + side) && find(qx, qy + side)) result++
            }

            val normalX = py - qy
            val normalY = qx - px
            if (find(px + normalX, py + normalY) && find(qx + normalX, qy + normalY)) {
                result2++
            }
        }
    }

    result.println()
    (result2 / 2).println()
}