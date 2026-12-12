package aoc2024

import java.util.PriorityQueue
import utils.Direction
import utils.Problem

/** --- Day 16: Reindeer Maze --- */
object Day16 : Problem<Int, Int> {
    override val year = 2024
    override val day = 16

    private fun List<String>.toGrid(): Map<Pair<Int, Int>, Char> = flatMapIndexed { r, row ->
        row.mapIndexed { c, x -> (r to c) to x }
    }
        .toMap()

    private fun Map<Pair<Int, Int>, Char>.find(target: Char): Pair<Int, Int> =
        entries
            .find {
                it.value == target
            }
            ?.key ?: error("Start not found")

    private operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>): Pair<Int, Int> =
        first + other.first to second + other.second

    private data class Tile(
        val position: Pair<Int, Int>,
        val direction: Direction,
        val cost: Int,
        val steps: MutableSet<Pair<Int, Int>> = mutableSetOf(),
    ) {
        val positionWithDirection = position to direction
    }

    override fun part1(input: List<String>): Int {
        val grid = input.toGrid()
        val start = grid.find('S')
        val end = grid.find('E')
        val priorityQueue = PriorityQueue<Tile>(compareBy { it.cost })
        priorityQueue.add(Tile(start, Direction.EAST, 0))
        val visited = mutableSetOf<Pair<Pair<Int, Int>, Direction>>()
        while (priorityQueue.isNotEmpty()) {
            val (position, direction, cost) = priorityQueue.poll()
            if (position == end) {
                return cost
            }
            visited += (position to direction)
            priorityQueue +=
                listOf(
                        Tile(position, direction.rotateLeft(), cost + 1000),
                        Tile(position, direction.rotateRight(), cost + 1000),
                        Tile(position + direction.diff, direction, cost + 1),
                    )
                    .filter { it.positionWithDirection !in visited && grid[it.position] != '#' }
        }
        error("No path found")
    }

    override fun part2(input: List<String>): Int {
        val grid = input.toGrid()
        val start = grid.find('S')
        val end = grid.find('E')
        val priorityQueue = PriorityQueue<Tile>(compareBy { it.cost })
        priorityQueue.add(Tile(start, Direction.EAST, 0, mutableSetOf(start)))
        val visited = mutableSetOf<Pair<Pair<Int, Int>, Direction>>()
        var resultCost = Int.MAX_VALUE
        val result = mutableSetOf<Pair<Int, Int>>()
        while (priorityQueue.isNotEmpty()) {
            val (position, direction, cost, steps) = priorityQueue.poll()
            if (position == end) {
                if (resultCost == Int.MAX_VALUE) {
                    resultCost = cost
                }
                if (cost == resultCost) {
                    result.addAll(steps)
                }
                continue
            }
            visited += (position to direction)
            priorityQueue +=
                listOf(
                        Tile(
                            position,
                            direction.rotateLeft(),
                            cost + 1000,
                            steps.toMutableSet().apply { add(position) },
                        ),
                        Tile(
                            position,
                            direction.rotateRight(),
                            cost + 1000,
                            steps.toMutableSet().apply { add(position) },
                        ),
                        Tile(
                            position + direction.diff,
                            direction,
                            cost + 1,
                            steps.toMutableSet().apply { add(position) },
                        ),
                    )
                    .filter { it.positionWithDirection !in visited && grid[it.position] != '#' }
        }
        return result.size + 1
    }
}
