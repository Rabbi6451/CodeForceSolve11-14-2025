package CodeForce1

fun main(){
    var x = readLine()!!.toInt()
    do{x++}while(x.toString().toSet().size!==x.toString().length)
    println(x)
}