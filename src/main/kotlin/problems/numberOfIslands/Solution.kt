package problems.numberOfIslands

/*
* 1. iterate over r,c
* 2. if tile in set, skip to next tile.
* 3. if 0, add to hash set,
* 4. if 1, add tile to stack and call exploreIsland()
* 4a. pop latest tile
* 4b. get neighbouring tiles
* 4c. filter neighbouring tiles to unseen land tiles only (1 and not in hash set)
* 4d. add each tile to stack
* 4e. when stack is empty, iterate island counter by one.
* 5. return island counter
*
*
* time: O(n * m)
* space: O(n * m)
* */

class Solution {
    fun numIslands(grid: Array<CharArray>): Int {
        val tileSet = HashSet<Pair<Int, Int>>()
        var islandCount = 0
        val islandTileStack = ArrayDeque<Pair<Int, Int>>()
        // n is grid height
        // m is grid width

        val n = grid.size // height
        val m = grid[0].size // width
        for (r in 0 until n) {
            for (c in 0 until m) {
                val tile = Pair(r, c)
                if (tileSet.contains(tile)) continue
                if (grid[r][c] == '0') {
                    tileSet.add(tile)
                    continue
                }
                // tile == '1'
                islandTileStack.add(Pair(r, c))
                exploreIslandTiles(grid, tileSet, islandTileStack)
                islandCount++
            }
        }

        return islandCount
    }

    fun exploreIslandTiles(
        grid: Array<CharArray>,
        tileSet: HashSet<Pair<Int, Int>>,
        islandTileStack: ArrayDeque<Pair<Int, Int>>,
    ) {
        while (!islandTileStack.isEmpty()) {
            val tile = islandTileStack.removeLast()
            tileSet.add(tile)
            getSurroundingTiles(tile.first, tile.second, grid)
                .filter { grid[it.first][it.second] == '1' }
                .filter { !tileSet.contains(Pair(it.first, it.second)) }
                .forEach { islandTileStack.addLast(Pair(it.first, it.second)) }
        }
    }

    fun getSurroundingTiles(
        r: Int,
        c: Int,
        grid: Array<CharArray>,
    ): List<Pair<Int, Int>> {
        val top = Pair(r - 1, c)
        val bottom = Pair(r + 1, c)
        val left = Pair(r, c - 1)
        val right = Pair(r, c + 1)

        val n = grid.size
        val m = grid[0].size

        val neighbouringTiles =
            listOf(top, bottom, left, right)
                .filter { it.first in 0 until n }
                .filter { it.second in 0 until m }

        return neighbouringTiles
    }
}
