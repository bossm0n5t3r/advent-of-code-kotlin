package aoc2024

import kotlin.math.abs
import utils.Problem

/** --- Day 1: Historian Hysteria --- */
object Day01 : Problem<Int, Long> {
    override val year = 2024
    override val day = 1

    override fun part1(input: List<String>): Int {
        val (left, right) =
            input
                .map { line ->
                    line.split(Regex("\\s+")).map { it.toInt() }.let { it.first() to it.last() }
                }
                .unzip()
        return left.sorted().zip(right.sorted()).sumOf { abs(it.first - it.second) }
    }

    override fun part2(input: List<String>): Long {
        val (left, right) =
            input
                .map { line ->
                    line.split(Regex("\\s+")).map { it.toLong() }.let { it.first() to it.last() }
                }
                .unzip()

        val frequencies = right.groupingBy { it }.eachCount()

        return left.sumOf { number -> number * frequencies.getOrDefault(number, 0) }
    }
}
