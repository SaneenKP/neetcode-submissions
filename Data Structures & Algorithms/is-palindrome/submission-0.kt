class Solution {
    fun isPalindrome(s: String): Boolean {
        val ns = StringBuilder()
        val rs = StringBuilder()
        var n = s.length

        var i = 0
        var j = n-1
        while(i <= n-1 && j >= 0){
            if(s[i].isDigit()) ns.append(s[i])
            if(s[i].isLetter()) ns.append(s[i].lowercaseChar())

            if(s[j].isDigit()) rs.append(s[j])
            if(s[j].isLetter()) rs.append(s[j].lowercaseChar())

            i++
            j--
        }
        return (ns.toString() == rs.toString())
    }
}
