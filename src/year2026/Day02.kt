package year2026

import common.println
import common.readInput

fun main() {
    val program = readInput(2026, "Day02").last()
    val waypoints = "roygbv"
    val positions = IntArray(35)
    val counts = IntArray(35)

    for (i in waypoints.indices) {
        positions[waypoints[i] - 'a'] = i
    }

    var result = 0L
    var current = 'r'
    for (c in program) {
        counts[c - 'a']++
        val partial = positions[c - 'a'] - positions[current - 'a']
        result += if (partial > 0) partial else partial + waypoints.length
        current = c
    }

    var result2 = 0L
    current = 'r'
    val reversedWaypoints = waypoints.first() + waypoints.substring(1).reversed()
    for (c in reversedWaypoints) {
        if (counts[c - 'a'] > 0) {
            val partial = positions[c - 'a'] - positions[current - 'a']
            result2 += if (partial > 0) partial else partial + waypoints.length
            result2 += (counts[c - 'a'] - 1L) * waypoints.length
            current = c
        }
    }

    result.println()
    result2.println()
}