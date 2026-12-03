package aoc2024

import utils.Problem

/** --- Day 3: Mull It Over --- */
object Day03 : Problem<Long, Long> {
    override val year = 2024
    override val day = 3

    private const val MUL = "mul"
    private const val MUL_PATTERN = "$MUL\\([0-9]{1,3},[0-9]{1,3}\\)"
    private const val DO = "do()"
    private const val DONT = "don't()"

    private val MUL_REGEX = Regex(MUL_PATTERN)
    private val DO_OR_DONT_OR_MUL_REGEX = Regex("do\\(\\)|don't\\(\\)|$MUL_PATTERN")

    override fun part1(input: List<String>): Long =
        MUL_REGEX.findAll(input.joinToString(""))
            .asIterable()
            .map { it.value }
            .toList()
            .sumOf { matched -> matched.calculate() }

    private fun String.calculate(): Long =
        this.substringAfter("$MUL(").substringBefore(")").split(",").fold(1) { acc, value ->
            acc * value.toLong()
        }

    override fun part2(input: List<String>): Long =
        DO_OR_DONT_OR_MUL_REGEX.findAll(input.joinToString(""))
            .map { it.value }
            .toList()
            .let { matchResultList ->
                var result = 0L
                var enabled = true
                for (matchResult in matchResultList) {
                    when {
                        matchResult.startsWith(MUL) -> {
                            if (enabled) {
                                result += matchResult.calculate()
                            }
                        }

                        matchResult == DO -> enabled = true
                        matchResult == DONT -> enabled = false
                    }
                }
                result
            }
}
