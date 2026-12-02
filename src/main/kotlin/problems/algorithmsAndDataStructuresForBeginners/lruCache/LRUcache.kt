package problems.algorithmsAndDataStructuresForBeginners.lruCache

/*
* get: O(1)
* put: O(1)
*
* space: O(c) where c is capacity
* */

class ListNode(
    val key: Int,
    var value: Int,
) {
    var next: ListNode? = null
    var previous: ListNode? = null
}

class LRUCache(
    capacity: Int,
) {
    val capacity = capacity
    private val map = mutableMapOf<Int, ListNode>()

    private val headSentinel = ListNode(-1, -1)
    private val tailSentinel = ListNode(-1, -1)

    init {
        headSentinel.next = tailSentinel
        tailSentinel.previous = headSentinel
    }

    private fun unlinkNode(node: ListNode) {
        node.previous?.next = node.next
        node.next?.previous = node.previous
        node.next = null
        node.previous = null
    }

    private fun insertAtHead(node: ListNode) {
        headSentinel.next?.previous = node
        node.next = headSentinel.next
        node.previous = headSentinel
        headSentinel.next = node
    }

    fun get(key: Int): Int {
        val node = map[key] ?: return -1
        unlinkNode(node)
        insertAtHead(node)

        return node.value
    }

    fun put(
        key: Int,
        value: Int,
    ) {
        val node = map[key]
        if (node != null) {
            node.value = value
            unlinkNode(node)
            insertAtHead(node)
        } else {
            val newNode = ListNode(key, value)
            map[key] = newNode
            insertAtHead(newNode)

            if (map.size > capacity) {
                val lastNode = checkNotNull(tailSentinel.previous) { "eviction on an empty list" }
                map.remove(lastNode.key)
                unlinkNode(lastNode)
            }
        }
    }
}
