package utils

/** Cardinal directions in clockwise order, with (row, column) offsets. */
enum class Direction(val diff: Pair<Int, Int>) {
    NORTH(-1 to 0),
    EAST(0 to 1),
    SOUTH(1 to 0),
    WEST(0 to -1);

    fun rotateLeft() = entries[(ordinal + entries.size - 1) % entries.size]

    fun rotateRight() = entries[(ordinal + 1) % entries.size]

    fun reverse() =
        when (this) {
            NORTH -> SOUTH
            SOUTH -> NORTH
            WEST -> EAST
            EAST -> WEST
        }
}

data class Point(
    val x: Int,
    val y: Int,
)
