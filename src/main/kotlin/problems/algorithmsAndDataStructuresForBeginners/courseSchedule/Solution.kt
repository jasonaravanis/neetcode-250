package problems.algorithmsAndDataStructuresForBeginners.courseSchedule

// time: O(V + E)
// space: O(V + E)

class Solution {
    fun canFinish(
        numCourses: Int,
        prerequisites: Array<IntArray>,
    ): Boolean {
        if (numCourses == 0) return true
        val coursePresMap = HashMap<Int, MutableSet<Int>>()
        val safeArray = BooleanArray(numCourses)
        val pathSet = mutableSetOf<Int>()

        for (numCourse in 0 until numCourses) {
            coursePresMap[numCourse] = mutableSetOf()
        }

        prerequisites.forEach {
            val course = it[0]
            val prerequisite = it[1]
            val coursePres = coursePresMap[course]
            coursePres?.add(prerequisite)
        }

        return (0 until numCourses).all { dfs(it, coursePresMap, pathSet, safeArray) }
    }

    private fun dfs(
        node: Int,
        coursePresMap: HashMap<Int, MutableSet<Int>>,
        pathSet: MutableSet<Int>,
        safeArray: BooleanArray,
    ): Boolean {
        if (safeArray[node]) return true
        if (pathSet.contains(node)) return false
        pathSet.add(node)
        val pres = coursePresMap[node] ?: throw Exception("missing preqs array")
        pres.forEach {
            val result = dfs(it, coursePresMap, pathSet, safeArray)
            if (!result) return false
        }
        safeArray[node] = true
        pathSet.remove(node)
        return true
    }
}
