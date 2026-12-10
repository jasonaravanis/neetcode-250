package problems.algorithmsAndDataStructuresForBeginners.robbingHouses

import kotlin.test.Test
import kotlin.test.assertEquals

class SolutionTest {
    private val solution = Solution()

    @Test
    fun `example 1`() {
        assertEquals(4, solution.rob(intArrayOf(1, 1, 3, 3)))
    }

    @Test
    fun `example 2`() {
        assertEquals(16, solution.rob(intArrayOf(2, 9, 8, 3, 6)))
    }

    @Test
    fun `single house`() {
        assertEquals(5, solution.rob(intArrayOf(5)))
    }

    @Test
    fun `two houses picks the richer one`() {
        assertEquals(9, solution.rob(intArrayOf(9, 2)))
    }

    @Test
    fun `all zeros`() {
        assertEquals(0, solution.rob(intArrayOf(0, 0, 0)))
    }
}
