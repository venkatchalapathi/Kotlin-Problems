import jdk.internal.vm.StackChunk.init
import java.util.EnumSet.range

fun main() {


    Student(1,2)

//    sortStringAscOrder("231234")

//    println(checkAnagrams("listen","tenlis"))


// Output: iklnot

//    println(sortStringDescOrder("hello"))

//    val v = sortString("hello")
//    println(v)
//
//    val input = "hello"
//    val result = sortString(input)
//    println(result)


//    println(sortStringDesc("12343212323"))

//    println(reverseStr("123"))

//    println(thiredHigh(listOf(1,2,3,4,5,6,7,42,1,321,1,1,23)))
}


class Student(a:Int,b:Int){
    val p: Int
    var q : Int
    init {
        p = a
        q = b
        println("$p")
        println("$q")
    }
}

fun sortStringAscOrder(s: String): String{

    //bubble sort anta
    var charArray = s.toCharArray()
    var n = charArray.size

    for(i in 0 .. n-1){
        for(j in 0 .. n-i-2){
            if (charArray[j] > charArray[j+1]){
                val t = charArray[j]
                charArray[j] = charArray[j+1]
                charArray[j+1] = t
            }
        }

    }
    print(charArray)
    return String(charArray)
}

fun sortStringDescOrder(s: String): String{

    //bubble sort anta
    var charArray = s.toCharArray()
    var n = charArray.size

    for(i in 0 .. n-1){
        for(j in 0 .. n-i-2){
            if (charArray[j] < charArray[j+1]){
                val t = charArray[j]
                charArray[j] = charArray[j+1]
                charArray[j+1] = t
            }
        }

    }
    return String(charArray)
}


fun checkAnagrams(s1: String,s2: String): Boolean{
    return  sortStringAscOrder(s1) == sortStringAscOrder(s2)
}

fun sortString(s: String): String{
    return s.toCharArray().sorted().joinToString("")
}

fun sortStringDesc(s: String): String{
    return s.toCharArray().sortDescending().toString()
}

fun reverseStr(s: String): String{
    val res = StringBuilder()
    for (char in s.length-1 downTo 0){
        res.append(s[char])
    }
    return res.toString()
}


fun thiredHigh(l:List<Int>):Int{
    return l.sortedDescending()[2]
}