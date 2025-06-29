import java.util.SortedSet

fun main() {
    val list = listOf(1,2,3) // Immutable
    println(list)

    var l = arrayListOf(1,2,3)
    println(l)

    var a = mutableListOf(1,2,3)
    println(a)

    println(unique(listOf(5,2,2,3,4,5,5,3,2)))
}

fun unique(l:List<Int>): Set<Int>{
    return l.toSortedSet()
}