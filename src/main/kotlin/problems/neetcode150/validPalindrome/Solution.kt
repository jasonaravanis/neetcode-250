package problems.neetcode150.validPalindrome

/*
* a pointer at the start (i)
* at a pointer at the end (j)
*
* while (i != j)
* if the pointer is a non-alphanumeric character go to next one
*
* we allow equivalent lowercase/uppercase characters
* a = 95 and a = 67
* if the s[i] != s[j] return false
*
* return true
*
* time: O(s.length)
* space: O(1)
* */

class Solution {
    fun isPalindrome(s: String): Boolean {
        var i = 0
        var j = s.length - 1

        while (j > i) {
            if (!s[i].isLetterOrDigit()) {
                i += 1
                continue
            }
            if (!s[j].isLetterOrDigit()) {
                j -= 1
                continue
            }
            if (s[i].uppercaseChar() != s[j].uppercaseChar()) {
                return false
            }
            i += 1
            j -= 1
        }
        return true
    }
}
