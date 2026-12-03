package aoc2024

import utils.Problem

/** --- Day 2: Red-Nosed Reports --- */
object Day02 : Problem<Int, Int> {
    override val year = 2024
    override val day = 2

    override fun part1(input: List<String>): Int = input.count { it.isSafe() }

    private fun String.isSafe(): Boolean = this.toIntList().isSafe()

    private fun String.toIntList() = this.split(" ").map { it.toInt() }

    private fun List<Int>.isSafe(): Boolean {
        val sign = this.last() > this.first()
        return this.windowed(2).let { chunked ->
            val diff = chunked.map { (r1, r2) -> r2 - r1 }
            diff.all { (it > 0) == sign && (if (sign) it else -it) in 1..3 }
        }
    }

    override fun part2(input: List<String>): Int = input.count { it.isSafeWithTolerate() }

    private fun String.isSafeWithTolerate(): Boolean {
        if (this.isSafe()) return true
        val levels = this.toIntList()
        for (i in levels.indices) {
            if (levels.filterIndexed { index, _ -> index != i }.isSafe()) {
                return true
            }
        }
        return false
    }
}
