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

fun testkotlin(){
    var lis = listOf(1,2,3,4,5)
    var finallist = lis.map{
        if(it%2 == 0) it*2 else it*3 }
    print(finallist)
}

fun main() {

//    val list = mutableListOf<Int>(1,2,3,4,5,6)
//
//    println(reverseList2(list))

//    val res = calculate(10,20){x,y-> x+y}
//    print(res)

    testkotlin()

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

fun reverseList2(list: MutableList<Int>): List<Int>{
    var start = 0
    var end = list.size - 1
    while (start < end){
        val temp = list[start]
        list[start] = list[end]
        list[end] = temp
        start++
        end--
    }
    return list
}

// Problem 2: Find Max Element —
fun maxOfList(list: List<Int>): Int{
    var max = 0
    for(i in list) {
        if (max < i) {
            max = i
        }
    }
    return max
}
fun calculate(x:Int,y:Int,add:(Int,Int)-> Int):Int{
    return add(x,y)
}