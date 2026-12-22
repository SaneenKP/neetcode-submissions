class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val rowVal = IntArray(10){ 0 }
        for(i in 0 until 9){
            for(j in 0 until 9){
                if(board[i][j].isDigit()){
                    val digit = board[i][j].digitToInt()
                    rowVal[digit]++
                    if(rowVal[digit] > 1) return false
                }
            }
            rowVal.fill(0)
        }
        for(i in 0 until 9){
            for(j in 0 until 9){
                if(board[j][i].isDigit()){
                    val digit = board[j][i].digitToInt()
                    rowVal[digit]++
                    if(rowVal[digit] > 1) return false
                }
            }
            rowVal.fill(0)
        }
        for(i in 0 until 9 step 3){
            for(j in 0 until 9 step 3){
                for(k in i until (i+3)){
                    for(l in j until (j+3)){
                        if(board[k][l].isDigit()){
                            val digit = board[k][l].digitToInt()
                            rowVal[digit]++
                            if(rowVal[digit] > 1) return false
                        }
                    }
                }
                rowVal.fill(0)
            }
        }
        return true
    }
}
