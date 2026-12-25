class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        val tset = mutableSetOf<List<Int>>()
        nums.sort()

        for(i in 0 until nums.size){
            var j = 0
            var k = nums.lastIndex
            var diff = 0 - nums[i]

            while(j < k){
                if(j==i){
                    j++
                    continue
                }
                if(k==i){
                    k--
                    continue
                }
                when{
                    nums[j] + nums[k] < diff -> j++
                    nums[j] + nums[k] > diff -> k--
                    nums[j] + nums[k] == diff -> {
                        val triplets = listOf(nums[i] , nums[j] , nums[k]).sorted()
                        tset.add(triplets)
                        j++
                        k--
                    }
                }
            }
        }

        return tset.toList()
    }
}
