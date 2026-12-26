class Solution {
    fun maxArea(heights: IntArray): Int {
        var max = 0
        var i = 0
        var j = heights.lastIndex
        while(i<j){
            val w = (j-i)
            val h = minOf(heights[i] , heights[j])
            max = maxOf(max , (w*h))
            when{
                heights[i] < heights[j] -> i++
                heights[i] > heights[j] -> j--
                heights[i] == heights[j] -> i++
            }
        }
        return max
    }
}
