fun main() {
    val (n, t) = readLine()!!.split(" ").map { it.toInt() }
    var queue = readLine()!!.toCharArray()

    repeat(t) {
        var i = 0
        while (i < n - 1) {
            if (queue[i] == 'B' && queue[i + 1] == 'G') {
                queue[i] = 'G'
                queue[i + 1] = 'B'
                i += 2
            } else {
                i += 1
            }
        }
    }

    println(queue.joinToString(""))
}