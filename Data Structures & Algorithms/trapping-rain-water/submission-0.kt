class Solution {
    fun trap(height: IntArray): Int {
        var total = 0
        var leftMax = IntArray(height.size)
        var rightMax = IntArray(height.size)
        var lm = 0
        var rm = 0
        for(i in 0 until height.size){
            lm = maxOf(lm , height[i])
            leftMax[i] = lm
        }
        for(j in height.size-1 downTo 0){
            rm = maxOf(rm , height[j])
            rightMax[j] = rm
        }

        for(i in 1 until height.size-1) total = total + maxOf(0, minOf(leftMax[i], rightMax[i]) - height[i])
        return total
    }
}
