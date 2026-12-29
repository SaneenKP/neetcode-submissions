class Solution {
    fun lengthOfLastWord(s: String): Int {
        var endIndex = s.lastIndex
        while(!s[endIndex].isLetter()) endIndex--
        var startIndex = endIndex 
        while(startIndex != -1 && !s[startIndex].isWhitespace()) startIndex--
        return endIndex - startIndex
    }
}
