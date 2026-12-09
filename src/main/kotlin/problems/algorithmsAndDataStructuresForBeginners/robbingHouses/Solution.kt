package problems.algorithmsAndDataStructuresForBeginners.robbingHouses

/*
* to know the value of robbing house i, we need to figure out the value of robbing houses i - 1 and i + 1
*
* value_i = nums[i] - value_i-1 - value_i+1
*
* but to work out value_i-1 we need to know value_i...
*
* unless we start at the beginning of the street.
* */

class Solution {
    fun rob(nums: IntArray): Int {
    }
}
