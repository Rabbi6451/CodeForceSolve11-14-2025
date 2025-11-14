package CodeForce1
fun main() {
    val s = readLine()!!
    val t = readLine()!!
    println(if (s == t.reversed()) "YES" else "NO")
}