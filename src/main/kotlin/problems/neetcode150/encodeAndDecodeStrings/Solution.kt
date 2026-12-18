package problems.neetcode150.encodeAndDecodeStrings

/*
* The trick is to add the lengths of each string into the encoded value
* so when we decode we can just skip to read each length, rather than trying to
* parse the strings themselves.
*
* time: O(n)
* space: O(n)
* */

class Solution {
    fun encode(strs: List<String>): String =
        strs
            .map {
                buildString {
                    append("${it.length}")
                    append("#")
                    append(it)
                }
            }.joinToString("")

    // "5#hello5#world"

    fun decode(str: String): List<String> {
        var i = 0
        val strs = mutableListOf<String>()
        var chunk = mutableListOf<Char>()

        while (i < str.length) {
            val char = str[i]

            if (char != '#') {
                chunk.add(char)
                i++
                continue
            } else {
                val count = chunk.joinToString("").toInt()
                val substr = str.substring(i + 1..(i + count))
                strs.add(substr)
                chunk.clear()
                i += count + 1
            }
        }
        return strs
    }
}
