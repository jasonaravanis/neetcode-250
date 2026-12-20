package problems.neetcode150.longestConsecutiveSequence

/*
* time: O(n)
* space: O(n)
*
* we avoid duplicate work by using the consumed set to skip indices that we have already used in a sequence
* */

class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val hashmap = mutableMapOf<Int, Int>()
        for ((i, num) in nums.withIndex()) {
            hashmap[num] = i
        }
        var maxLength = 0
        val consumed = mutableSetOf<Int>()
        for (num in nums) {
            if (consumed.contains(num)) continue
            var next = num + 1
            var previous = num - 1
            var length = 1
            while (true) {
                if (hashmap.containsKey(next)) {
                    consumed.add(next)
                    length++
                    next += 1
                } else if (hashmap.containsKey(previous)) {
                    consumed.add(previous)
                    length++
                    previous -= 1
                } else {
                    break
                }
            }
            maxLength = maxOf(length, maxLength)
        }
        return maxLength
    }
}
