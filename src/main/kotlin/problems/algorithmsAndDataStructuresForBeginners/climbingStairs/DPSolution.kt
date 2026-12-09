package problems.algorithmsAndDataStructuresForBeginners.climbingStairs

/*
* to know how many ways to get to n steps,
* I need to know how many ways to get to n-1 steps and n-2 steps
* from n-1 steps there is only one way to get to n (take one step)
* from n-2 steps there is two ways to get to n (take one step, then another step, or take two steps)
*
* n , f , c
* 0 , 0 , 0
* 1 , 1 , 1
* 2 , 1 , 2
* 3 , 1 , 3
* 4 , 2 , 5
* 5 , 3
*
* 0 and 1 are special cases
* for n = 2, there is 2 ways
* for n = 3, there is the ways to get to (n-2) plus 2, and the ways to get to (n - 1) + 1
*
* */

class DPSolution {
    fun climbStairs(n: Int): Int {
        if (n <= 1) return n

        val dp = arrayOf(0, 1)

        repeat(n) {
            val tmp = dp[1]
            dp[1] = dp[0] + dp[1]
            dp[0] = tmp
        }

        return dp[1]
    }
}
