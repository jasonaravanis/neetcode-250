package problems.algorithmsAndDataStructuresForBeginners.uniquePaths2

/*
* The same logic holds as before, the number of ways to get to cell i,j
* is the sum of the ways to get to i,j+1 and i+1,j
*
* Adding obstacles just means that at some cells there is a new base condition, the number
* of ways to get to that cell is 0 (because it's a block)
*
* time: O(m * n)
* space: O(n) where is n is the grid width
* */

class Solution {
    fun uniquePathsWithObstacles(obstacleGrid: Array<IntArray>): Int {
        val gridWidth = obstacleGrid[0].size
        val gridHeight = obstacleGrid.size
        if (obstacleGrid[gridHeight - 1][gridWidth - 1] == 1) return 0
        var previousRow = IntArray(gridWidth) { 0 }
        var currentRow = IntArray(gridWidth) { 0 }
        currentRow[gridWidth - 1] = 1

        for (r in gridHeight - 1 downTo 0) {
            for (c in gridWidth - 1 downTo 0) {
                if (r == gridHeight - 1 && c == gridWidth - 1) continue

                currentRow[c] =
                    when {
                        obstacleGrid[r][c] == 1 -> 0
                        c == gridWidth - 1 -> previousRow[c]
                        else -> currentRow[c + 1] + previousRow[c]
                    }
            }
            previousRow = currentRow
        }

        return previousRow[0]
    }
}
