package aoc2024

import utils.Problem

/** --- Day 11: Plutonian Pebbles --- */
object Day11 : Problem<Long, Long> {
    override val year = 2024
    override val day = 11

    private fun Long.splitInTwo(): List<Long> {
        val whole = toString()
        return listOf(
            whole.substring(0, whole.length / 2).toLong(),
            whole.substring(whole.length / 2).toLong(),
        )
    }

    private fun Long.blink() =
        when {
            this == 0L -> listOf(1L)
            this.toString().length % 2 == 0 -> this.splitInTwo()
            else -> listOf(this * 2024)
        }

    private data class CacheKey(
        val stone: Long,
        val i: Int,
    )

    private fun countStones(
        cache: MutableMap<CacheKey, Long>,
        stone: Long,
        i: Int,
        limit: Int,
    ): Long =
        cache.getOrPut(CacheKey(stone, i)) {
            if (i == limit) 1L else stone.blink().sumOf { countStones(cache, it, i + 1, limit) }
        }

    override fun part1(input: List<String>): Long {
        val stones = input.first().split(" ").map { it.toLong() }
        val cache = mutableMapOf<CacheKey, Long>()
        return stones.sumOf { countStones(cache, it, 0, 25) }
    }

    override fun part2(input: List<String>): Long {
        val stones = input.first().split(" ").map { it.toLong() }
        val cache = mutableMapOf<CacheKey, Long>()
        return stones.sumOf { countStones(cache, it, 0, 75) }
    }
}
