package problems.algorithmsAndDataStructuresForBeginners.validAnagram

/*
* Brute force:
* for each letter in string1, count how many times it occurs in string1 and how many times it occurs in string2
* Also, make sure string1 and string2 are the same length
* double counting of letters we have seen before
*
* we want to count the number of occurrences for each letter once.

*
two strings are anagrams if they contain the same occurrences count for each char
*
* So we can make a map of chars:occurrences for each string
*
* Then iterate over each key in one map and compare with the same key in the second map?
*
* But what happens the second map contains keys the first one does not?
* We can check if that's the case by checking the length of both strings, they need to be equal.
*
* time: O(s) to create mapS, O(t) to create mapT, O(s) to check each map entry. Means: O(s) + O(t)
* space: O(1) because each map can only contain up to 26 entries (one for each char letter)
* */

class Solution {
    fun isAnagram(
        s: String,
        t: String,
    ): Boolean {
        if (s.length != t.length) return false

        val mapS = s.groupingBy { it }.eachCount()
        val mapT = t.groupingBy { it }.eachCount()

        mapS.keys.forEach {
            if (mapT[it] != mapS[it]) return false
        }

        return true
    }
}
