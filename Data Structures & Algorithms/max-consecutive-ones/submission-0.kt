class Solution {
    fun findMaxConsecutiveOnes(nums: IntArray): Int {
        var m = 0
        var c = 0
        for(n in nums){

            if(n == 1) {
                c++
                m = maxOf(c,m)
                }
            else {
                c = 0
            }
        }
        return m
    }
}
