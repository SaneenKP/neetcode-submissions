class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val mp = mutableMapOf<Int,Int>()
        val minHeap = PriorityQueue<Map.Entry<Int,Int>>(compareBy{it.value})
        for(n in nums){ 
            mp[n] = (mp[n] ?: 0) + 1
        }
        for(u in mp.entries){
            minHeap.add(u)
            if(minHeap.size > k){
                 minHeap.poll()
            }
        }

        return minHeap.map{ it.key }.toIntArray()
    }
}
