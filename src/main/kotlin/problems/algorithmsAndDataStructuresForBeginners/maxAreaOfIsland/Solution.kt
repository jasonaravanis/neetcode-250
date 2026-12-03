package problems.algorithmsAndDataStructuresForBeginners.maxAreaOfIsland

/*
* grid is a 2d array of 1,0
* an island is a group of 1s connected horizontally or vertically
* assume grid surrounded by water
* the area of island is defined as the number of cells within the island
*
* return the maximum area of an island in grid. if no island exists, return 0
*
* grid can be 50 x 50
*
* My thoughts:
*
* it is unclear if more than one island can exist in the grid.
*
* so we need a hashset to keep track of seen tiles
* 1. go to tile
* 2. if tile 0, add to hashset and go to next tile
* 3. if tile 1, add to stack of island tiles
* 4. call getIslandArea()
* 5. create a areaSize counter
* 6. pop tile from stack, mark as seen, iterate counter, get neighbouring tiles
* 7. add unseen neighbouring land tiles to stack
* 8. keep popping until no land tiles in stack
* 9. store areaSize in global, if it is bigger than current areaSize.
* 10. go to next tile
* 11. after all tiles, return answer
*
* time: O(m * n)
* space: O(m * n)
* */

data class Tile(val r: Int, val c: Int)

class Solution {
    val knownTileSet = HashSet<Tile>()
    val islandTileStack = ArrayDeque<Tile>()
    var maxIslandArea = 0


    fun maxAreaOfIsland(grid: Array<IntArray>): Int {
        for (r in grid.indices) {
            for (c in grid[0].indices) {
                val tile = Tile(r, c)
                if (knownTileSet.contains(tile)) continue
                if (grid[tile.r][tile.c] == 0) {
                    knownTileSet.add(tile)
                    continue
                }
                // tile is new, and is land
                islandTileStack.addLast(tile)
                val islandSize = getIslandSize(grid)
                maxIslandArea = maxOf(maxIslandArea, islandSize)
            }
        }

        return maxIslandArea
    }

    fun getIslandSize(grid: Array<IntArray>): Int {
        var islandSize = 0
        while (!islandTileStack.isEmpty()) {
            val tile = islandTileStack.removeLast()
            if (knownTileSet.contains(tile)) continue else knownTileSet.add(tile)
            islandSize++
            getNeighbouringLandTiles(tile, grid[0].size, grid.size )
                .filter { grid[it.r][it.c] == 1 }
                .filter { !knownTileSet.contains(it) }
                .forEach { islandTileStack.addLast(it) }
        }
        return islandSize
    }

    fun getNeighbouringLandTiles(tile: Tile, gridWidth: Int, gridHeight: Int): List<Tile> {
        val top = Tile(tile.r - 1, tile.c)
        val bottom = Tile(tile.r + 1, tile.c)
        val left = Tile(tile.r, tile.c - 1)
        val right = Tile(tile.r, tile.c + 1)

        val neighbouringTiles = listOf(top, bottom, left, right)
            .filter { it.r in 0 until gridHeight}
            .filter { it.c in 0 until gridWidth}

        return neighbouringTiles
    }
}













