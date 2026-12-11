package aoc2026

import utils.Problem
import utils.runProblem

/** --- Day 2: Fulminating Farmland --- */
object Day02 : Problem<Int, Int> {
    override val year = 2026
    override val day = 2

    private val distance =
        mapOf(
            'r' to 0,
            'o' to 1,
            'y' to 2,
            'g' to 3,
            'b' to 4,
            'v' to 5,
        )

    override fun part1(input: List<String>): Int {
        val program = input.single()
        var cur = 0
        return program.sumOf { waypoint ->
            val [next, distance] = getNextAndDistance(cur, waypoint)
            cur = next
            distance
        }
    }

    private fun getNextAndDistance(pos: Int, c: Char): Pair<Int, Int> {
        val next = distance[c] ?: error("Unknown waypoint")
        return next to
            if (next > pos) {
                next - pos
            } else {
                next - pos + 6
            }
    }

    override fun part2(input: List<String>): Int {
        return part1(listOf(input.single().rearranged()))
    }

    private fun String.rearranged(): String {
        val counts = groupingBy { it }.eachCount()
        check(counts.keys.all { it in distance }) { "Unknown waypoint" }
        return buildString(length) {
            for (waypoint in "rvbgyo") {
                repeat(counts[waypoint] ?: 0) { append(waypoint) }
            }
        }
    }
}

fun main() {
    Day02.runProblem(3937, 6397)
}
