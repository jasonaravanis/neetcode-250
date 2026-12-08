package problems.algorithmsAndDataStructuresForBeginners.cloneGraph

class Node(
    var `val`: Int,
) {
    var neighbors: ArrayList<Node?> = ArrayList()
}

/*
* We need a data structure to store each node and it's list of neighbours
* that can be a hashmap (or it could be an array of arrays but going to keep it as a hash map)
*
* so for node i:
*   if set doesn't contain node i, add it to the set
*   loop through each neighbour:
*       for neighbour node j:
*           if set contains node skip it
*           else go into that node and process its neighbours
*
* by skipping seen nodes we avoid double counting
* */

class Solution {
    fun cloneGraph(node: Node?): Node? {
        val visited = HashMap<Int, Node>()
        if (node == null) return null
        val newNode = cloneNode(node, visited)
        return newNode
    }

    private fun cloneNode(
        originalNode: Node,
        visited: HashMap<Int, Node>,
    ): Node {
        val nodeIndex = originalNode.`val`
        val newNode = Node(nodeIndex)
        visited[nodeIndex] = newNode
        val nonNullNeighbours = originalNode.neighbors.filterNotNull()
        for (neighbor in nonNullNeighbours) {
            val index = neighbor.`val`
            var node: Node? = null
            if (visited.containsKey(index)) {
                node = visited[index]
            } else {
                val newNeighbourNode = cloneNode(neighbor, visited)
                node = newNeighbourNode
            }
            newNode.neighbors.add(node)
        }
        return newNode
    }
}
