package CodeForce1

fun main(){
    var y = readLine()!!.toInt()
    do{y++}while(y.toString().toSet().size!=y.toString().length)
    println(y)
}