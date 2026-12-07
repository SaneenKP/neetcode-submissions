class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val mp = mutableMapOf<Int,Int>()
        var maxBucket = 0
        for(n in nums){ 
            mp[n] = (mp[n] ?: 0) + 1
            val m = mp[n] ?: 0
            if(m > maxBucket) maxBucket = m
        }
        val bucketList = Array(maxBucket + 1){ ArrayList<Int>() }
        for(entry in mp){
            bucketList[entry.value].add(entry.key)
        }

        var index = 0
        val result = IntArray(k)
        for(freq in bucketList.lastIndex downTo 1){
            for(num in bucketList[freq]){
                result[index++] = num
                if(index==k) return result
            }
        }

        return result
    }
}
