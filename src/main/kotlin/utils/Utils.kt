package utils

import java.math.BigInteger
import java.security.MessageDigest

private object InputResources {
    fun open(path: String) =
        requireNotNull(javaClass.classLoader.getResourceAsStream(path)) {
            "Input resource not found: $path"
        }
}

fun String.asInputStream() = InputResources.open("aoc$this")

/** Reads and works for each line from the given input txt file. */
fun String.readInputForEachLine(work: (String) -> Unit) =
    this.asInputStream().bufferedReader().forEachLine {
        work(it)
    }

fun <T> String.mapInputForEachLine(work: (String) -> T): List<T> =
    this.readInput().map {
        work(it)
    }

fun String.readInput() = this.asInputStream().bufferedReader().use { it.readLines() }

fun <T> solve(
    year: Int,
    function: (lines: List<String>) -> T,
): T = function(readInput(year))

/** Converts string to md5 hash. */
fun String.md5() =
    BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
        .toString(16)
        .padStart(32, '0')

/** Print first and Verify first == second */
fun <T> Pair<T, T>.verify() {
    println(first)
    require(first == second) {
        error("first != second - first: $first, second: $second")
    }
}

/** Reads the puzzle input lines for the given [year] and [day]. */
fun readInput(
    year: Int,
    day: Int,
): List<String> {
    val path = "$year/Day${day.toString().padStart(2, '0')}.txt"
    val lines = path.readInput()
    require(lines.any { it.isNotBlank() }) { "Input resource is blank: aoc$path" }
    return lines
}

/** Reads the puzzle input for legacy solutions that infer the day from the caller. */
fun readInput(year: Int): List<String> {
    val name = Throwable().stackTrace.first { it.className.contains("Day") }.fileName
    requireNotNull(name) { "Not found file name" }
    val day = name.substringBefore(".kt").removePrefix("Day").toInt()
    return readInput(year, day)
}

fun Map<Pair<Int, Int>, Char>.debug() {
    val (rKeys, cKeys) = keys.unzip()
    val (minR, maxR) = rKeys.run { minOrNull() to maxOrNull() }
    val (minC, maxC) = cKeys.run { minOrNull() to maxOrNull() }
    requireNotNull(minR)
    requireNotNull(maxR)
    requireNotNull(minC)
    requireNotNull(maxC)
    for (r in minR..maxR) {
        for (c in minC..maxC) {
            print(this[r to c])
        }
        println()
    }
    println()
}
