package aoc2024

import utils.Problem

/** --- Day 7: Bridge Repair --- */
object Day07 : Problem<Long, Long> {
    override val year = 2024
    override val day = 7

    private fun dfs(
        candidates: List<Long>,
        expectResult: Long,
        cur: Long,
        idx: Int,
        includeConcat: Boolean = false,
    ): Long {
        if (idx == candidates.size) {
            return if (cur == expectResult) cur else 0
        }
        val candidate = candidates[idx]
        return maxOf(
            dfs(candidates, expectResult, cur + candidate, idx + 1, includeConcat),
            dfs(candidates, expectResult, cur * candidate, idx + 1, includeConcat),
            if (includeConcat)
                dfs(candidates, expectResult, "$cur$candidate".toLong(), idx + 1, true)
            else 0,
        )
    }

    private fun String.getCalibrationResult(): Long {
        val (rawExpectResult, rawCandidates) = split(": ").map { it.trim() }
        val expectResult = rawExpectResult.toLong()
        val candidates = rawCandidates.split(" ").map { it.toLong() }
        return dfs(candidates, expectResult, candidates[0], 1)
    }

    override fun part1(input: List<String>): Long = input.sumOf { it.getCalibrationResult() }

    private fun String.getCalibrationResultWithConcat(): Long {
        val (rawExpectResult, rawCandidates) = split(": ").map { it.trim() }
        val expectResult = rawExpectResult.toLong()
        val candidates = rawCandidates.split(" ").map { it.toLong() }
        return dfs(candidates, expectResult, candidates[0], 1, true)
    }

    override fun part2(input: List<String>): Long = input.sumOf { line ->
        line.getCalibrationResultWithConcat()
    }
}
