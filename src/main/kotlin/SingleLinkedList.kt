package org.example

class SingleLinkedList : CustomList {
    private var head: Node? = null
    private var _size: Int = 0

    class Node(var value: Int, var next: Node? = null)

    override val size: Int get() = _size

    override fun add(element: Int) {
        val newNode = Node(element)
        if (head == null) {
            head = newNode
        } else {
            var curr = head
            while (curr?.next != null) {
                curr = curr.next
            }
            curr?.next = newNode
        }
        _size++
    }  // ← ЗАКРЫВАЕМ add

    override operator fun set(index: Int, value: Int) {
        if (index !in 0..size - 1) {
            throw IndexOutOfBoundsException("Index: $index, Size: $_size")
        }
        var curr = head
        var currIndex = 0
        while (currIndex < index) {
            curr = curr?.next
            currIndex++
        }
        curr?.value = value
    }

    override fun addFirst(element: Int) {
        val newNode = Node(element)
        newNode.next = head
        head = newNode
        _size++
    }

    override operator fun get(index: Int): Int {
        if (index !in 0..size - 1) {
            throw IndexOutOfBoundsException("Index: $index, Size: $_size")
        }
        var curr = head
        var currIndex = 0
        while (currIndex < index) {
            curr = curr?.next
            currIndex++
        }
        return curr?.value ?: throw NullPointerException()
    }

    override fun indexOf(element: Int): Int {
        var curr = head
        var index = 0
        while (curr != null) {
            if (curr.value == element) {
                return index
            }
            curr = curr.next
            index++
        }
        return -1
    }

    override fun remove(element: Int): Boolean {
        if (head == null) return false
        if (head?.value == element) {
            head = head?.next
            _size--
            return true
        }
        var prev = head
        var curr = head?.next
        while (curr != null) {
            if (curr.value == element) {
                prev?.next = curr.next
                _size--
                return true
            }
            prev = curr
            curr = curr.next
        }
        return false
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var curr = head
            override fun hasNext(): Boolean = curr != null
            override fun next(): Int {
                if (!hasNext()) throw NoSuchElementException()
                val value = curr?.value ?: throw NoSuchElementException()
                curr = curr?.next
                return value
            }
        }
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also { it.add(item) }
            }
    }
}