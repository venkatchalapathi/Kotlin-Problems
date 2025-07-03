import java.util.EnumSet.range

fun main() {

    sortStringAscOrder("231234")

//    println(checkAnagrams("listen","tenlis"))


// Output: iklnot
}

fun sortStringAscOrder(s: String): String{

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

fun sortStringManually(inputString: String): String {
    // Convert the string to a mutable character array
    val charArray = inputString.toCharArray()
    val n = charArray.size

    // Implement Bubble Sort
    for (i in 0 until n - 1) {
        for (j in 0 until n - i - 1) {
            if (charArray[j] > charArray[j + 1]) {
                // Swap characters
                val temp = charArray[j]
                charArray[j] = charArray[j + 1]
                charArray[j + 1] = temp
            }
        }
    }

    // Convert the sorted character array back to a string
    return String(charArray)
}


fun checkAnagrams(s1: String,s2: String): Boolean{
    return  sortStringAscOrder(s1) == sortStringAscOrder(s2)
}