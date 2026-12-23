class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        if(nums.size == 0) return 0
        if(nums.size == 1) return 1
        val hset = nums.toHashSet()
        var maxLength = 0
        for(i in nums){
            if(!hset.contains(i-1)){
                var c = i
                var l = 1
                while(hset.contains(c+1)){
                    c++
                    l++
                }
                maxLength = maxOf(maxLength, l)
            }
        }
        return maxLength
    }
}
