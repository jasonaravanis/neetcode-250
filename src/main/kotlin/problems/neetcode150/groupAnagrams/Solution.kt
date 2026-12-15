package problems.neetcode150.groupAnagrams

/*
* We need to achieve two things:
* 1. be able to tell if two strings are anagrams
* 2. Avoid duplicated work. ensure we don't repeatedly compare two strings
*
* We can achieve this by:
*
* map each string to a Pair<String, Hash> where the hash represents the occurance of chars in the string
* We should be able to compare two hashes to tell if the strings are anagrams, the hashes should be the same
*
* Once we have that, we can put the Pairs in an array
*
* Then we start with the first element, we add it to a hashmap. The key is the hash, the value is an array of strings
* we traverse the array of pairs
* if we find one with a hash that we've already seen we add it to the existing key array in the hash map
* if it's a new hash we add it as a key to the hashmap and set the value array to include that node
* We keep going until the end of the pairs array
*
* time complexity:
* to compute the hash for a string we need to traverse each char in the string to get the count of each char
* ... or maybe we can first make a copy of the string, sort it alphabetically? Thats O(n * log(n)) where n is string length
* ... if we don't sort it, I think we can create a hash that looks like this, each lowercase alphabetical char followed
* by its occurrence count in the string: for "abc" it would be a1b1c1d0e0f0g0e0 all the way to z
* time complexity of that if O(c) because we need to go through each character.
*
*
* So time complexity to calculate the hash is O(c), where c is the string length
* Then we need to do that n times, where n is the number of strings
* So to compute the hashes is O(n * c)
* then to iterate over each Pair of string:hash and insert in the hash map is O(n)
*
* so that simplifies to O(n * c)
*
* for space:
* the hash is always constant size O(1)
* the array is O(n)
* the hashmap is O(n)
*
* So that simplifies to O(n)
*
* */

class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> =
        strs
            .map { Pair(encodeString(it), it) }
            .groupBy({ it.first }, { it.second })
            .values
            .toList()

    private fun encodeString(s: String): String {
        val counts = s.groupingBy { it }.eachCount()
        return ('a'..'z').joinToString("") { "$it${counts[it] ?: 0}" }
    }
}
