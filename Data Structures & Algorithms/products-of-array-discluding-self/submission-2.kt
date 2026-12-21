class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val l = IntArray(nums.size)
        val r = IntArray(nums.size)
        l[0] = 1
        r[nums.lastIndex] = 1

        for(i in 1 until nums.size) l[i] = l[i-1] * nums[i-1]
        for(i in (nums.lastIndex-1) downTo 0) r[i] = r[i+1] * nums[i+1]
        for(i in nums.indices) r[i] = l[i] * r[i]
        return r
    }
}
