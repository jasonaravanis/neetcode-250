package problems.neetcode150.topKFrequentElements

import java.util.PriorityQueue

/*
Simple Solution:
Iterate through array
create a count for each seen element
sort the counts highest to lowest
return the kth largest counts
time: O(n log(n))
space: O(n)

Optimal Solution:
Iterate through array
create a count for each seen element
add Pair<count, int> to a min heap
If min heap is greater than size k, pop root
time: O(n * log(k))
space: O(n + k) (n for the count array, k for min heap) k is bounded by n anyway so it simplifies to O(n)
*/

class Solution {
    fun topKFrequent(
        nums: IntArray,
        k: Int,
    ): IntArray {
        val minHeap = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })
        val counts =
            nums
                .asList()
                .groupingBy { it }
                .eachCount()

        for (entry in counts.entries) {
            minHeap.add(Pair(entry.value, entry.key))
            if (minHeap.size > k) {
                minHeap.poll()
            }
        }

        return minHeap.map { it.second }.toIntArray()
    }
}
