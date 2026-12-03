package aoc2025

import utils.Problem
import utils.runProblem

object Day01 : Problem<Int, Int> {
    override val year = 2025
    override val day = 1

    private val directionSign = mapOf("L" to -1, "R" to 1)

    private fun String.toSign() = requireNotNull(directionSign[this])

    private fun String.toSignAndDistance() = this.take(1).toSign() to this.substring(1).toInt()

    override fun part1(input: List<String>) =
        input
            .runningFold(50) { acc, line ->
                val (sign, distance) = line.toSignAndDistance()
                ((acc + sign * distance) % 100 + 100) % 100
            }
            .count { it == 0 }

    override fun part2(input: List<String>): Int {
        var result = 0
        input.runningFold(50) { acc, line ->
            val (sign, distance) = line.toSignAndDistance()

            result += zerosDuring(acc, sign, distance)

            var tmp = acc + sign * distance
            while (tmp < 0) {
                tmp += 100
            }
            tmp % 100
        }

        return result
    }

    private fun zerosDuring(
        start: Int,
        sign: Int,
        dist: Int,
    ): Int {
        var remainingDistance =
            if (sign > 0) {
                (100 - start) % 100
            } else {
                start % 100
            }

        if (remainingDistance == 0) {
            remainingDistance = 100
        }

        return if (dist < remainingDistance) {
            0
        } else {
            1 + (dist - remainingDistance) / 100
        }
    }
}

fun main() {
    Day01.runProblem(1180, 6892)
}
