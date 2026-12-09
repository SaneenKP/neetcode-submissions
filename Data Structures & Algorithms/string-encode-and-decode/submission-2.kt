class Solution {

val delimitter = '\uE000'
    fun encode(strs: List<String>): String {
        if(strs.isEmpty()) return ""
        var result = "${strs[0].length}${delimitter}${strs[0]}"
        for(i in 1 until strs.size) result = "${result}${strs[i].length}${delimitter}${strs[i]}"
        return result
    }

    fun decode(str: String): List<String> {
        val result = mutableListOf<String>()
        var i = 0
        var j = i+1
        while(i < str.length){
            if(str[j] == delimitter ){
                val size = str.substring(i,j).toInt()
                j++
                val end = j+size
                val ss = str.substring(j,end)
                result.add(ss)
                i=end
                j = i+1
            }else{
                j++
            }
        }

        return result
    }
}
