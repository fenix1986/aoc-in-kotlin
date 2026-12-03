package year2026

import common.println
import common.readInput

fun solve(input: List<String>): Pair<Long, Long> {
    val counts = input.map { it.toLong() }.groupingBy { it }.eachCount()

    fun product(ascending: Boolean): Long {
        val sorted =
            if (ascending) counts.entries.sortedBy { it.value } else counts.entries.sortedByDescending { it.value }
        val cutoff = sorted[2].value
        return sorted.takeWhile { if (ascending) it.value <= cutoff else it.value >= cutoff }
            .fold(1L) { result, entry -> result * entry.key }
    }

    return product(false) to product(true)
}

fun main() {
    val (part1, part2) = solve(readInput(2026, "Day01"))
    part1.println()
    part2.println()
}