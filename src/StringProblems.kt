import kotlin.math.min

/*
* 1. Alternate Characters Merge
* Given two strings s1 = "abcde" and s2 = "12345", merge them character by character → "a1b2c3d4e5".
*
*
2. Increasing Merge Pattern
Merge s1 and s2 but take 1 char, then 2 chars, then 3 chars... until both strings are consumed.
Example:
s1 = "abcdef", s2 = "123456"
Output → "a1bc23def456"
*
*
* 3. Zig-Zag Merge
Merge two strings in a zig-zag pattern.
Example:
s1 = "abc", s2 = "123456"
Output → "a1b2c3 456"
(Stop when the shorter string ends, then append remaining of longer string.)
*
*
* */

fun main() {
    task1()
    task2()
}

fun task1(){
    val s1 = "abcde"
    val s2 = "12345"
    var i = 0
    var j = 0

    var result = StringBuilder()
    while (i < s1.length || j < s2.length){

        result.append(s1[i],s2[j])
        i++
        j++
    }
    println(result)
}

fun task2(){
    val s1 = "abcdef"
    val s2 = "123456"
    var i = 0
    var j = 0
    var counter = 1
    var result = StringBuilder()

    while (i < s1.length || j < s2.length){

        if (i < s1.length){
            val endI = minOf(i+counter,s1.length)
            result.append(s1.substring(i,endI))
            i = endI
        }

        if (j < s2.length){
            val endJ = minOf(j+counter,s2.length)
            result.append(s2.substring(j,endJ))
            j = endJ
        }

        counter ++
    }
    println(result)

}