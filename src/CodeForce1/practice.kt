package CodeForce1

fun main() {
    val input= readLine()
        val numbers = readLine()?.split(" ")?.mapNotNull { it.toIntOrNull() }
        val sum = numbers?.sum()
    if (sum != null) {
        if (sum >0) {
            println("Hard")
        }else{
            println("Easy")
        }
    }
    }

