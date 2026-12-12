package aoc2022

import utils.readInputForEachLine
import utils.verify

/** --- Day 5: Supply Stacks --- */
fun main() {
    fun parseCraftsFromString(
        str: String,
        stacks: MutableMap<Int, ArrayDeque<Char>>,
    ) = run {
        str.chunked(4)
            .map { str -> str.trim() }
            .forEachIndexed { index, str ->
                if (str.isNotBlank()) {
                    val stack = stacks.getOrPut(index + 1) { ArrayDeque() }
                    if (str.startsWith('[')) stack.addFirst(str[1])
                }
            }
    }

    fun part1(): String {
        val stacks = sortedMapOf<Int, ArrayDeque<Char>>()

        var parseStack = true
        "2022/Day05.txt"
            .readInputForEachLine {
                if (parseStack) {
                    if (it.isNotBlank()) {
                        parseCraftsFromString(it, stacks)
                    } else {
                        parseStack = false
                    }
                } else {
                    val [craftsToMove, from, to] =
                        it.split("move", "from", "to").drop(1).map { s -> s.trim().toInt() }

                    repeat(craftsToMove) {
                        stacks.getValue(to).addLast(stacks.getValue(from).removeLast())
                    }
                }
            }

        return stacks.values.joinToString("") { it.last().toString() }
    }

    fun part2(): String {
        val stacks = sortedMapOf<Int, ArrayDeque<Char>>()

        var parseStack = true
        "2022/Day05.txt"
            .readInputForEachLine {
                if (parseStack) {
                    if (it.isNotBlank()) {
                        parseCraftsFromString(it, stacks)
                    } else {
                        parseStack = false
                    }
                } else {
                    val [craftsToMove, from, to] =
                        it.split("move", "from", "to").drop(1).map { s -> s.trim().toInt() }

                    val moved = ArrayDeque<Char>()
                    repeat(craftsToMove) {
                        moved.addFirst(stacks.getValue(from).removeLast())
                    }
                    stacks.getValue(to).addAll(moved)
                }
            }

        return stacks.values.joinToString("") { it.last().toString() }
    }

    (part1() to "VWLCWGSDQ").verify()
    (part2() to "TCGLQSLPW").verify()
}
