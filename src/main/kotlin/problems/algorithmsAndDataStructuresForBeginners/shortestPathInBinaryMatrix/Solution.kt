package problems.algorithmsAndDataStructuresForBeginners.shortestPathInBinaryMatrix //

/*
* we want to do breadth first expansion over each layer
* so 0,0 is layer 0, possible paths from there are layer 1, possible paths from layer 1 are layer 2 etc.
* to add a tile to a layer it needs to be unknown, unblocked, and connected to previous tile
* we want to process each tile in a layer before proceeding to process child tiles in the next layer
*
*   time complexity: O(n * n) because at worst we visit every tile once
*   space complexity: O(n * n) because stack and hash set at worst can contain every tile once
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
                val tile = layerTilesQueue.removeFirst()
                layerTileCount--
                if (tile.r == grid.size - 1 && tile.c == grid.size - 1) return layerCount + 1
                if (knownTiles.contains(tile)) continue else knownTiles.add(tile)
                getNeighbouringTiles(tile, grid.size)
                    .filter { grid[tile.r][tile.c] == 0 }
                    .forEach { layerTilesQueue.addLast(it) }
            }
            layerCount++
        }
        return -1
    }

    private fun getNeighbouringTiles(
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
