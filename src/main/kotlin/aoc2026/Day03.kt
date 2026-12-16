package aoc2026

import utils.Problem
import utils.runProblem

/** --- Day 3: Foggy Forest --- */
object Day03 : Problem<Int, Int> {
    override val year = 2026
    override val day = 3

    override fun part1(input: List<String>): Int = countSquares(input, allowRotation = false)

    override fun part2(input: List<String>): Int = countSquares(input, allowRotation = true)

    private fun countSquares(input: List<String>, allowRotation: Boolean): Int {
        val sortedTrees = input.getTrees()
        val trees = sortedTrees.toSet()
        var result = 0
        for (i in sortedTrees.indices) {
            val leftUp = sortedTrees[i]
            for (j in i + 1 until sortedTrees.size) {
                val rightUp = sortedTrees[j]
                if (!leftUp.isValid(rightUp, allowRotation)) continue
                val others = leftUp.getOtherCoordinates(rightUp)
                if (others.all { it in trees }) result++
            }
        }
        return result
    }

    private fun List<String>.getTrees(): List<Pair<Int, Int>> = flatMapIndexed { r, row ->
        row.mapIndexedNotNull { c, char ->
            if (char == '#') r to c else null
        }
    }

    private fun Pair<Int, Int>.isValid(rightUp: Pair<Int, Int>, allowRotation: Boolean): Boolean {
        val (first, second) = this
        if (first > rightUp.first) return false
        if (second >= rightUp.second) return false
        if (!allowRotation && rightUp.first != first) return false
        return true
    }

    private fun Pair<Int, Int>.getOtherCoordinates(rightUp: Pair<Int, Int>): List<Pair<Int, Int>> {
        val leftUp = this
        val diff = rightUp.first - leftUp.first to rightUp.second - leftUp.second
        val leftDown = leftUp move diff.rotate90()
        val rightDown = leftDown move diff
        return listOf(leftDown, rightDown)
    }

    private infix fun Pair<Int, Int>.move(diff: Pair<Int, Int>): Pair<Int, Int> {
        return (first + diff.first) to (second + diff.second)
    }

    private fun Pair<Int, Int>.rotate90(): Pair<Int, Int> {
        return (-second to first)
    }
}

fun main() {
    Day03.runProblem(394, 1968)
}
