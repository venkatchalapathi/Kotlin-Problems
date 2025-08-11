/*
*Level 1 – Warm-up
- Reverse a List
- Given a list of integers, reverse it in place (don’t use .reversed()).
- Find Max Element
- Return the largest number from a list.
- Sum of Elements
- Return the sum of all elements in a list.
*
* */

fun main() {

    val list = listOf<Int>(1,2,3,4,5,6)

    println(reverseList1(list))

}

fun reverseList(list: List<Int>): List<Int>{
    return list.reversed()
}

fun reverseList1(list: List<Int>) : List<Int>{
    var temp = mutableListOf<Int>()
    for(i in list.size-1 downTo 0){
        temp.add(list[i])
    }
    return temp
}