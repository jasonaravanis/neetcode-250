package problems.algorithmsAndDataStructuresForBeginners.rottingOranges

// time: O(m * n)
// space: O(m * n)
class OptimalSolution {
    fun orangesRotting(grid: Array<IntArray>): Int {
        val rows = grid.size
        val cols = grid[0].size
        val queue = ArrayDeque<IntArray>()
        var fresh = 0

        // Seed the queue with every rotten cell at once (minute 0).
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                when (grid[r][c]) {
                    2 -> queue.addLast(intArrayOf(r, c))
                    1 -> fresh++
                }
            }
        }

        if (fresh == 0) return 0

        val directions =
            arrayOf(
                intArrayOf(1, 0),
                intArrayOf(-1, 0),
                intArrayOf(0, 1),
                intArrayOf(0, -1),
            )
        var minutes = 0

        // One pass through the current queue = one minute.
        while (queue.isNotEmpty() && fresh > 0) {
            minutes++
            repeat(queue.size) {
                val (r, c) = queue.removeFirst()
                for ((dr, dc) in directions) {
                    val nr = r + dr
                    val nc = c + dc
                    if (nr in 0 until rows && nc in 0 until cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2
                        fresh--
                        queue.addLast(intArrayOf(nr, nc))
                    }
                }
            }
        }

        return if (fresh == 0) minutes else -1
    }
}
