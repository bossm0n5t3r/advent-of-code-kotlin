package aoc2026

import kotlin.test.Test
import kotlin.test.assertEquals
import utils.part1
import utils.part2

class Day03Test {
    @Test
    fun part1() {
        assertEquals(394, Day03.part1())
    }

    @Test
    fun part2() {
        assertEquals(1968, Day03.part2())
    }

    @Test
    fun `axis aligned square`() {
        val input =
            listOf(
                "##",
                "##",
            )

        assertEquals(1, Day03.part1(input))
        assertEquals(1, Day03.part2(input))
    }

    @Test
    fun `rotated square`() {
        val input =
            listOf(
                ".#.",
                "#.#",
                ".#.",
            )

        assertEquals(0, Day03.part1(input))
        assertEquals(1, Day03.part2(input))
    }

    @Test
    fun `multiple overlapping squares`() {
        val input =
            listOf(
                "###",
                "###",
                "###",
            )

        assertEquals(5, Day03.part1(input))
        assertEquals(6, Day03.part2(input))
    }
}
