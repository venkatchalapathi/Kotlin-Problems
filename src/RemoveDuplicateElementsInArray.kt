fun main() {
//    val input = listOf<Int>(1,2,3,4,4,9,10,20,20,21,19)
//    println(input.toSet())  // Simple and single line solution

//    print(call(input))

    doTheSome()
}

fun doTheSome(){
    val s1 = "abcdefghij"
    val s2 = "1234567890"
    var counter = 1
    var i = 0
    var j = 0

    var result = StringBuilder()
    while (i < s1.length || j < s2.length){
        var endI = i+counter
        endI = if (endI>s1.length) s1.length else endI
        if (i < s1.length){
            result.append(s1.substring(i,endI))
        }
        i = endI

        var endJ = j+counter
        endJ = if (endJ>s2.length) s2.length else endJ

        if (j < s2.length){
            result.append(s2.substring(j,endJ))
        }
        j = endJ
        counter++
    }
    print(result)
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

/*
*
* fun main() {

    var input = mutableListOf<Int>(1,1,2,3,3,4,5,5)


    for(i in input){
        if(giveCount(input,i) == 1){
            println(i)
        }
    }

}

fun giveCount(list:List<Int>,number:Int):Int{
    var counter = 0
    for(i in list){
        if(i==number){
            counter+=1
        }
    }
    return counter
}
*
* */
