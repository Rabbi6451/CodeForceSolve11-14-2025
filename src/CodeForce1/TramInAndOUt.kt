package CodeForce1

fun main() {
    val n = readLine()!!.toInt()
    var current = 0
    var maxCapacity = 0

    repeat(n) {
        val (exit, enter) = readLine()!!.split(" ").map { it.toInt() }
        current = current - exit + enter
        if (current > maxCapacity) maxCapacity = current
    }

    println(maxCapacity)
}