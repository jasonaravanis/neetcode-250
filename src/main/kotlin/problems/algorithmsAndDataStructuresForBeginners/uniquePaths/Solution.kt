package problems.algorithmsAndDataStructuresForBeginners.uniquePaths

/*
* BRUTE FORCE
*
* to get the number of paths where I am,
* I need to get the number of paths from the cell to my right
* plus the number of from the cell to my bottom
* recursively follow until base cases:
*   1. I'm off the grid, return 0
*   2. I'm at the destination, return 1
*
* Every valid path from the origin to the terminal cell will have m - 1 downward moves and n - 1 rightward moves
*
* At each cell I can make one of two choices, go right or go down
*
* So the decision tree has a height of m + n - 2 and doubles branches at each layer
*
* So the time complexity is O(2^(m+n))
*
* If I solve this recursively I will have at most m+n frames in the stack, so space complexity is O(m + n)
*
* OPTIMAL
*
* I can calculate this using bottom up dynamic programming.
*
* To get the paths from each cell, I need to know only the cell to the right and the cell to the bottom.
* I know any cell of the rightside of the grid has a value of 0
* So to get the values for cells in row i we only need to know the value of the cells in row i + 1
*
* We can generate the cell values for the bottom row using our base case (0 off the grid)
*
* To get this algorithm to work we need to start with 1 in the terminal cell
*
* We don't need to continually store all the rows, we can just keep track of two rows.
*
* time: O(m * n)
* space: O(n)
*  */

class Solution {
    fun uniquePaths(
        m: Int,
        n: Int,
    ): Int {
        var currentRow = IntArray(n) { 0 }
        var previousRow = IntArray(n) { 1 }

        repeat(m - 1) {
            for (i in currentRow.size - 1 downTo 0) {
                val right = if (i == currentRow.size - 1) 0 else currentRow[i + 1]
                val bottom = previousRow[i]
                currentRow[i] = right + bottom
            }
            previousRow = currentRow
        }
        return previousRow[0]
    }
}
