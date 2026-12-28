class Solution {
    fun isSubsequence(s: String, t: String): Boolean {
        var i = 0
        var j = 0
        val ss = s.length
        val ts = t.length
        while(j < ts && i<ss){
            if(s[i] == t[j]){
                i++
                j++
            }else{
                j++
            }
        }
        if(i == ss) return true
        return false
    }
}
