package aoc2026

import utils.Problem
import utils.runProblem

/** --- Day 1: Dusty Shed --- */
object Day01 : Problem<Int, Int> {
    override val year = 2026
    override val day = 1

    private fun List<String>.idCountsSortedByFrequency() = groupingBy {
        it
    }
        .eachCount()
        .toList()
        .sortedBy { it.second }

    override fun part1(input: List<String>): Int =
        input
            .idCountsSortedByFrequency()
            .takeLast(3)
            .map { it.first.toInt() }
            .fold(1) { product, id -> product * id }

    override fun part2(input: List<String>): Int =
        input
            .idCountsSortedByFrequency()
            .take(3)
            .map { it.first.toInt() }
            .fold(1) { product, id -> product * id }
}

fun main() {
    Day01.runProblem(289762200, 67156852)
}
