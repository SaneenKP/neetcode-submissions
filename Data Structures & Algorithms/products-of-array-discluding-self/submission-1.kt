class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val result = IntArray(nums.size)
        val l = IntArray(nums.size)
        val r = IntArray(nums.size)
        l[0] = 1
        r[nums.lastIndex] = 1

        for(i in 1 until nums.size) l[i] = l[i-1] * nums[i-1]
        for(i in (nums.lastIndex-1) downTo 0) r[i] = r[i+1] * nums[i+1]
        for(i in nums.indices) result[i] = l[i] * r[i]
        return result
    }
}
