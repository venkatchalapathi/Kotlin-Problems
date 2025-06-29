import kotlin.system.measureNanoTime

fun main() {
    println(checkEvenOrOdd(22))

    println(reverseString("Hello"))

    println(revWithoutFn("Hello"))

    println(rev2("Hello"))

    val time = measureNanoTime {
        println(rev2("Venkat Chalapathi"))
    }
    println("Execution Time: $time ns")

    printMemoryUsage()

    println(isPalindrome("amma"))
}

fun checkEvenOrOdd(i:Int): String{
    return if (i%2 == 0) "Even" else "Odd"
}

fun reverseString(s: String): String{
    return s.reversed()
}

fun revWithoutFn(s: String) : String{
    var a = ""
    for (i in 0..s.length-1){
        a = "${s[i]}$a"
    }
    return a
}
fun rev2(s: String): String{
    var a = StringBuilder()
    for (i in s.length-1 downTo 0){
        a.append(s[i])
    }
    return a.toString()
}

fun printMemoryUsage() {
    val runtime = Runtime.getRuntime()
    val usedMemInKB = (runtime.totalMemory() - runtime.freeMemory()) / 1024
    println("Used memory: ${usedMemInKB} KB")
}

fun isPalindrome(s: String): Boolean{
    return (s == s.reversed())
}