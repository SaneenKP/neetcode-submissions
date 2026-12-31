class Solution {
    fun vowelStrings(words: Array<String>, queries: Array<IntArray>): IntArray {
        val vowels = setOf('a' , 'e', 'i', 'o', 'u')
        val result = mutableListOf<Int>()
        val f = IntArray(words.size)
        val fsq = IntArray(words.size)
        for(i in 0 until words.size) f[i] = if(words[i].first() in vowels && words[i].last() in vowels) 1 else 0
        fsq[0] = f[0]
        for(i in 1 until f.size) fsq[i] = f[i] + fsq[i-1]
        for(i in 0 until queries.size){
            val l = queries[i][0]
            val r = queries[i][1]
            if(l == 0){
                result.add(fsq[r])
            }else{
                result.add(fsq[r] - fsq[l-1])
            }
        }

        return result.toIntArray()
    }
}