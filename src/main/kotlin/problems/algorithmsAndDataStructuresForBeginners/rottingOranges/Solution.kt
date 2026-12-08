package problems.algorithmsAndDataStructuresForBeginners.rottingOranges

// time: O(m * n)
// space: O(m * n)

class Solution {
    private enum class TileState(
        val code: Int,
    ) {
        EMPTY(0),
        FRESH(1),
        ROTTEN(2),
    }

    private data class Tile(
        val r: Int,
        val c: Int,
        val state: TileState,
    )

    fun orangesRotting(grid: Array<IntArray>): Int {
        val layerTiles = ArrayDeque<Tile>()

        val initialRottenTiles = getTilesByState(grid, TileState.ROTTEN)
        val initialFreshTiles = getTilesByState(grid, TileState.FRESH)

        if (initialFreshTiles.isEmpty()) return 0
        if (initialRottenTiles.isEmpty()) return -1

        var layerCount = 0
        var freshTileCount = initialFreshTiles.count()
        layerTiles.addAll(initialRottenTiles)

        while (!layerTiles.isEmpty()) {
            var unprocessedLayerTileCount = layerTiles.size

            while (unprocessedLayerTileCount > 0) {
                val tile = layerTiles.removeFirst()
                unprocessedLayerTileCount--
                if (grid[tile.r][tile.c] != 2) {
                    grid[tile.r][tile.c] = TileState.ROTTEN.code
                    freshTileCount--
                }

                if (freshTileCount == 0) return layerCount
                // otherwise get the next layer tiles
                getAdjacentTiles(tile, grid)
                    .filter { it.state == TileState.FRESH }
                    .forEach {
                        layerTiles.addLast(it)
                    }
            }

            layerCount++
        }

        return -1
    }

    private fun getTileStateByCoordinates(
        r: Int,
        c: Int,
        grid: Array<IntArray>,
    ): TileState {
        val gridValue = grid[r][c]

        return when (gridValue) {
            0 -> TileState.EMPTY
            1 -> TileState.FRESH
            else -> TileState.ROTTEN
        }
    }

    private fun getTilesByState(
        grid: Array<IntArray>,
        tileState: TileState,
    ): List<Tile> {
        val tileList = mutableListOf<Tile>()
        for (i in grid.indices) {
            for (j in grid[0].indices) {
                if (getTileStateByCoordinates(i, j, grid) == tileState) {
                    tileList.add(Tile(i, j, tileState))
                }
            }
        }

        return tileList
    }

    private fun getAdjacentTiles(
        tile: Tile,
        grid: Array<IntArray>,
    ): List<Tile> {
        val (r, c) = tile

        val top = Pair(r - 1, c)
        val bottom = Pair(r + 1, c)
        val left = Pair(r, c - 1)
        val right = Pair(r, c + 1)

        return listOf(top, bottom, left, right)
            .filter { it.first in 0 until grid.size }
            .filter { it.second in 0 until grid[0].size }
            .map { Tile(it.first, it.second, getTileStateByCoordinates(it.first, it.second, grid)) }
    }
}
