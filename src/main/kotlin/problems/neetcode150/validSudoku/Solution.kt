package problems.neetcode150.validSudoku

class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val rows = Array(9) { HashSet<Char>() }
        val cols = Array(9) { HashSet<Char>() }
        val squares = Array(9) { HashSet<Char>() }

        for (r in 0 until 9) {
            for (c in 0 until 9) {
                val symbol = board[r][c]
                if (symbol == '.') continue
                val row = rows[r]
                val col = cols[c]
                val square = squares[(r / 3) * 3 + (c / 3)]

                if (row.contains(symbol) || col.contains(symbol) || square.contains(symbol)) return false

                row.add(symbol)
                col.add(symbol)
                square.add(symbol)
            }
        }

        return true
    }
}
