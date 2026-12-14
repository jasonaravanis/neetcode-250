package problems.algorithmsAndDataStructuresForBeginners.longestCommonSubsequence

/*
* i1 and i2 at 0
* maxLength = 0
* currentLength = 0
* while (i1 < text1.size - 1)
*   if text1[i1] == text2[i2]
*       increment currentLength
*       increment i1
*       increment i2
*       continue
*   if text1[i1] != text2[i2]
*       for (j in i2 until text2.size - 1)
*           if (text1[i1] == text2[j])
*               increment currentLength
*               increment i1
*               i2 = j
*               break for loop, go to next cycle of while loop
*       maxLength = maxOf(maxLength, currentLength)
*       currentLength = 0
*       i1++
*       i2 = 0
*
* return maxLength
*
* */

class Solution {
    fun longestCommonSubsequence(
        text1: String,
        text2: String,
    ): Int {
        val grid = Array(text1.length + 1) { IntArray(text2.length + 1) { 0 } }
        for (i in text1.lastIndex downTo 0) {
            for (j in text2.lastIndex downTo 0) {
                if (text1[i] == text2[j]) {
                    grid[i][j] = 1 + grid[i + 1][j + 1]
                } else {
                    grid[i][j] = maxOf(grid[i][j + 1], grid[i + 1][j])
                }
            }
        }

        return grid[0][0]
    }
}
