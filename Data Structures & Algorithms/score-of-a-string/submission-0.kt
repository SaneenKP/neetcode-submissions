class Solution {
    fun scoreOfString(s: String): Int {
        var sum = 0
        for(i in 0 until s.length-1) sum = sum + abs(s[i+1] - s[i])
        return sum
    }
}
