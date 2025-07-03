import java.util.EnumSet.range

fun main() {

//    sortStringAscOrder("231234")

//    println(checkAnagrams("listen","tenlis"))


// Output: iklnot

//    println(sortStringDescOrder("hello"))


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
    return ""
}