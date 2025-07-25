fun main() {
    val input = listOf<Int>(1,2,3,4,4,9,10,20,20,21,19)
//    println(input.toSet())  // Simple and single line solution

//    print(call(input))

}

fun uniquee(list: List<Int>):List<Int>{
    return list.distinct().toList()
}

fun call(list: List<Int>): List<Int>{

    val temp = mutableListOf<Int>()

    for(i in list){
        if (!temp.contains(i)){
            temp.add(i)
        }
    }
    return temp
}