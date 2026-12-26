class Solution {
    fun maxArea(heights: IntArray): Int {
        var max = 0
        var i = 0
        var j = heights.size-1
        while(i<j){
            val w = (j-i)
            val h = if(heights[i] < heights[j]) heights[i] else heights[j]
            val v = w*h
            if(v>max) max = v
            while (i < j && heights[i] <= h) {i++}
            while (i < j && heights[j] <= h) {j--}
        }
        return max
    }
}
