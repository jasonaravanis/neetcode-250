package problems.neetcode150.evaluateReversePolishNotation

class Solution {
    val operations =
        mapOf<String, (Int, Int) -> Int>(
            "+" to { a, b -> a + b },
            "-" to { a, b -> a - b },
            "*" to { a, b -> a * b },
            "/" to { a, b -> a / b },
        )

    fun evalRPN(tokens: Array<String>): Int {
        val operands = ArrayDeque<Int>()

        for (token in tokens) {
            if (operations.contains(token)) {
                val op1 = operands.removeLast()
                val op2 = operands.removeLast()
                val result = operations.getValue(token)(op2, op1)
                operands.addLast(result)
            } else {
                operands.addLast(token.toInt())
            }
        }
        return operands.removeLast()
    }
}
