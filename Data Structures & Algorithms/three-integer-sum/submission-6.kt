class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        val result = mutableListOf<List<Int>>()
        nums.sort()

        for(i in 0 until (nums.size-2)){
            var j = (i+1)
            var k = nums.lastIndex
            val diff = 0 - nums[i]

            if(nums[i] > 0) break
            if(i > 0 && nums[i]==nums[i-1]) continue

            while(j<k){
                val sum = nums[j] + nums[k]
                when{
                    sum < diff -> {
                        j++
                        while(j < k && nums[j] == nums[j-1]) j++
                    }
                    sum > diff -> {
                        k--
                        while(j < k && nums[k] == nums[k+1]) k--
                    }
                    sum == diff -> {
                        result.add(listOf(nums[i], nums[j], nums[k]))
                        j++
                        k--
                        while(j < k && nums[j] == nums[j-1]) j++
                        while(j < k && nums[k] == nums[k+1]) k--
                    }
                }
            }
        }

        return result
    }
}
