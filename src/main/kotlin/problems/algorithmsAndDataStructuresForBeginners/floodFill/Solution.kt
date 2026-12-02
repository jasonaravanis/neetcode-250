package problems.algorithmsAndDataStructuresForBeginners.floodFill

/*
* time: O(m * n)
* space: O(m * n)
* */

class Solution {
    fun floodFill(
        image: Array<IntArray>,
        sr: Int,
        sc: Int,
        color: Int,
    ): Array<IntArray> {
        val initColor = image[sr][sc]

        fillPixel(image, sr, sc, color, initColor)

        return image
    }

    fun fillPixel(
        image: Array<IntArray>,
        r: Int,
        c: Int,
        color: Int,
        initColor: Int,
    ) {
        val pixel = image[r][c]
        if (pixel == color) return
        if (pixel != initColor) return

        image[r][c] = color

        val neighbours = getSurroundingPixels(image, r, c)
        neighbours.forEach { fillPixel(image, r = it.first, c = it.second, color, initColor) }
    }

    private fun getSurroundingPixels(
        image: Array<IntArray>,
        r: Int,
        c: Int,
    ): List<Pair<Int, Int>> {
        val top = Pair(r - 1, c)
        val bottom = Pair(r + 1, c)
        val left = Pair(r, c - 1)
        val right = Pair(r, c + 1)

        val neighbours = listOf(top, bottom, left, right)

        val rowCount = image.size
        val colCount = image[0].size

        val filteredNeighbours =
            neighbours
                .filter { it.first in 0 until rowCount }
                .filter { it.second in 0 until colCount }

        return filteredNeighbours
    }
}
