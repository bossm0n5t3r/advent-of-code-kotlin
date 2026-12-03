package utils

interface Problem<P1, P2> {
    val year: Int
    val day: Int

    fun part1(input: List<String>): P1

    fun part2(input: List<String>): P2
}

/** Reads this problem's puzzle input. */
fun Problem<*, *>.readInput(): List<String> = readInput(year, day)

/** Solves part 1 with this problem's puzzle input. */
fun <P1> Problem<P1, *>.part1(): P1 = part1(readInput())

/** Solves part 2 with this problem's puzzle input. */
fun <P2> Problem<*, P2>.part2(): P2 = part2(readInput())

fun <P1, P2> Problem<P1, P2>.runProblem(
    part1Answer: P1,
    part2Answer: P2,
) {
    println("=== ${this::class.simpleName} ===")
    println()

    val input = readInput()

    val part1 = runCatching {
        part1(input)
    }
        .onFailure {
            println("Failed part1(): ${it.message}")
            it.printStackTrace()
        }
        .getOrNull()
    val part2 = runCatching {
        part2(input)
    }
        .onFailure {
            println("Failed part2(): ${it.message}")
            it.printStackTrace()
        }
        .getOrNull()

    println()
    println("part1: $part1, expected: $part1Answer, result: ${part1 == part1Answer}")
    println("part2: $part2, expected: $part2Answer, result: ${part2 == part2Answer}")
}
