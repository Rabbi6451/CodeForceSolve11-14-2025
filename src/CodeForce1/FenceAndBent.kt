package CodeForce1

fun main() {
    val (n, h) = readLine()!!.split(" ").map { it.toInt() }
    val heights = readLine()!!.split(" ").map { it.toInt() }

    var width = 0
    for (height in heights) {
        width += if (height > h) 2 else 1
    }

    println(width)
}