package utils

import java.io.File
import java.math.BigInteger
import java.security.MessageDigest

private const val RESOURCE_PATH = "src/main/resources"

fun String.asInputStream() = File("$RESOURCE_PATH/aoc$this").inputStream()

/** Reads and works for each line from the given input txt file. */
fun String.readInputForEachLine(work: (String) -> Unit) =
    this.asInputStream().bufferedReader().forEachLine {
        work(it)
    }

fun <T> String.mapInputForEachLine(work: (String) -> T): List<T> =
    this.asInputStream().bufferedReader().readLines().map {
        work(it)
    }

fun String.readInput() = this.asInputStream().bufferedReader().readLines()

fun <T> solve(
    year: Int,
    function: (lines: List<String>) -> T,
): T = function(getInputFile(year).readLines())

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

/** Returns the puzzle input file for the given [year] and [day]. */
internal fun inputFile(
    year: Int,
    day: Int,
): File = File("$RESOURCE_PATH/aoc$year/Day${day.toString().padStart(2, '0')}.txt")

private fun File.requireReadable(): File {
    require(isFile) { "Input file not found: $path" }
    require(readText().isNotBlank()) { "Input file is blank: $path" }
    return this
}

/** Reads the puzzle input lines for the given [year] and [day]. */
fun readInput(
    year: Int,
    day: Int,
): List<String> = inputFile(year, day).requireReadable().readLines()

fun getInputFile(year: Int): File {
    val name = Throwable().stackTrace.first { it.className.contains("Day") }.fileName
    requireNotNull(name) { "Not found file name" }
    val day = name.substringBefore(".kt").removePrefix("Day").toInt()
    return inputFile(year, day).requireReadable()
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
