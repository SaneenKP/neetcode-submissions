class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var i = 0
        var j = numbers.lastIndex
        var sol = IntArray(2)
        while(i < j){
            val sum = numbers[i] + numbers[j]
            if(sum == target){
                sol[0] = (i+1)
                sol[1] = (j+1)
                break
            }
            if(sum < target){
                i++
                continue
            }
            if(sum > target){
                j--
                continue
            }
        }
        return sol
    }
}
