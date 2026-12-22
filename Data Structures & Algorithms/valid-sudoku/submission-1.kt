class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val rowF = Array(9){ BooleanArray(10) }
        val colF = Array(9){ BooleanArray(10) }
        val subF = Array(9){ BooleanArray(10) }

        for(i in 0 until 9){
            for(j in 0 until 9){
                if(board[i][j].isDigit()){
                    val boardValue = board[i][j].digitToInt()
                    val sub = (i/3) * 3 + (j/3)

                    if(rowF[i][boardValue]) return false else rowF[i][boardValue] = true
                    if(colF[j][boardValue]) return false else colF[j][boardValue] = true
                    if(subF[sub][boardValue]) return false else subF[sub][boardValue] = true
                }
            }
        }
        
        return true
    }
}
