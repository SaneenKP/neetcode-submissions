class Solution {
    fun isPalindrome(s: String): Boolean {
        var n = s.length

        var i = 0
        var j = n-1
        while(i <= n-1 && j >= 0){

            if(!s[i].isLetterOrDigit()){
                i++
                continue
            }
            if(!s[j].isLetterOrDigit()){
                j--
                continue
            }

            if(s[i].lowercaseChar() == s[j].lowercaseChar()){
                i++
                j--
            }else{
                return false
            }
        }
        return true
    }
}
