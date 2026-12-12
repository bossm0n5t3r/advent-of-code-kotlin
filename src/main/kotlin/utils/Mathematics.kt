package utils

fun gcd(
    a: Long,
    b: Long,
): Long {
    if (b == 0L) return a
    return gcd(b, a % b)
}

fun lcm(
    a: Long,
    b: Long,
): Long = a * b / gcd(a, b)
