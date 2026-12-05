package problems.algorithmsAndDataStructuresForBeginners.shortestPathInBinaryMatrix

import problems.algorithmsAndDataStructuresForBeginners.shortestPathInBinaryMatrix.Solution.Tile

/*
*
*   if tile i,j is the terminus (n-1,n-1) return the layer count + 1
*   if tile is known, skip
*   mark tile as known
*   from tile i,j get all squares that are unvisited, connected, and not blocked
*   i.e we are expanding in breadth layers, each layer can have multiple tiles
*   so layer l is l tiles away from the origin 0,0
*   each time we go to a new layer we increment layer count by one
*   add each cell to a stack, that stack is a layer
*   while stack is not empty, process each tile to create the next layer
*   when stack is empty, move to the next tile
*
*   time complexity: O(n * n) because at worst we visit every tile once
*   space complexity: O(n * n) because stack and hash set at worst can contain every tile once
*
*
*   we start with a tile and to get the next layer we calculate the next layer tiles
*   I want to process all the tiles in a layer to check if they are the terminus before
*   beginning to process tiles in the next layer. I can do that with a queue instead of a stack.
*
* */

class Solution {
    private data class Tile(
        val r: Int,
        val c: Int,
    )

    fun shortestPathBinaryMatrix(grid: Array<IntArray>): Int {
        val knownTiles = HashSet<Tile>()
        val layerTilesQueue = ArrayDeque<Tile>()
        var layerCount = 0
        if (grid[0][0] == 1) return -1
        val origin = Tile(0, 0)

        layerTilesQueue.addFirst(origin)
        while (!layerTilesQueue.isEmpty()) {
            var layerTileCount = layerTilesQueue.size
            while (layerTileCount > 0) {
                layerTileCount--
                val tile = layerTilesQueue.removeFirst()
                if (knownTiles.contains(tile)) continue else knownTiles.add(tile)
                if (tile.r == grid.size - 1 && tile.c == grid.size - 1) return layerCount + 1
                getSurroundingTiles(tile, grid.size)
                    .filter { grid[it.r][it.c] != 1 }
                    .filter { !knownTiles.contains(it) }
                    .forEach { layerTilesQueue.addLast(it) }
            }
            layerCount++
        }

        return -1
    }

    private fun getSurroundingTiles(
        tile: Tile,
        gridSize: Int,
    ): List<Tile> {
        val (r, c) = tile

        val top = Tile(r - 1, c)
        val bottom = Tile(r + 1, c)
        val left = Tile(r, c - 1)
        val right = Tile(r, c + 1)
        val topLeft = Tile(r - 1, c - 1)
        val topRight = Tile(r - 1, c + 1)
        val bottomLeft = Tile(r + 1, c - 1)
        val bottomRight = Tile(r + 1, c + 1)

        val tiles =
            listOf(top, bottom, left, right, topLeft, topRight, bottomLeft, bottomRight)
                .filter { it.r in 0 until gridSize }
                .filter { it.c in 0 until gridSize }

        return tiles
    }
}
