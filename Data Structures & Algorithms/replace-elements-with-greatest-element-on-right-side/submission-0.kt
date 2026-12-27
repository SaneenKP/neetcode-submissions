class Solution {
    fun replaceElements(arr: IntArray): IntArray {
        val result = IntArray(arr.size)
        var max = arr[arr.lastIndex]
        result[arr.lastIndex]  = -1
        for(i in arr.lastIndex-1 downTo 0){
            max = maxOf(arr[i+1] , max)
            result[i] = max
        }
        return result
    }
}
