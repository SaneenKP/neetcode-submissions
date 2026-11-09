class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val mp = mutableMapOf<Int, Int>()
        for(i in nums){
            mp[i] = (mp[i] ?: 0)+1
        }
        return mp.entries.sortedByDescending{ it.value }.take(k).map{it.key}.toIntArray()
    }
}
