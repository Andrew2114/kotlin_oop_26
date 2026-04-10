package org.example.list
import org.example.CustomList


open class SingleLinkedList : CustomList {
    protected var _size: Int = 0
    protected var head: Node? = null
    protected var tail: Node? = null

    protected class Node (
        var value: Int,
        var next: Node? = null
    )

    override val size: Int
        get() = _size

    override fun add(element: Int) {
        val newNode = Node(element)
        if (head == null){
            head = newNode
            tail = newNode
        }
        else {
            tail?.next = newNode
            tail = newNode
        }
        _size++
    }

    override operator fun set(index: Int, value: Int) {
        if (index !in 0..size-1){
            throw IndexOutOfBoundsException("Index $index out of bounds for size $size")
        }
        var curr = head
        var currIndex = 0
        while (currIndex != index) {
            curr = curr?.next
            currIndex++
        }
        curr?.value = value
    }

    override fun addFirst(element: Int) {
        var newNode = Node(element)
        newNode.next = head
        head = newNode
        if (tail == null){
            tail = newNode
        }
        _size++
    }

    override operator fun get(index: Int): Int {
        if (index !in 0..size-1){
            throw IndexOutOfBoundsException("Index $index out of bounds for size $size")
        }
        var curr = head
        var currIndex = 0
        while (currIndex < index) {
            curr = curr?.next
            currIndex++
        }
        return curr?.value ?: throw IndexOutOfBoundsException()
    }

    override fun indexOf(element: Int): Int {
        var curr = head
        var index = 0
        while (curr != null){
            if (curr.value == element){
                return index
            }
            curr = curr.next
            index++
        }
        return -1
    }

    override fun remove(element: Int): Boolean {
        if (head?.value == element){
            head = head?.next
            if (head == null) {
                tail = null
            }
            _size--
            return true
        }
        var curr = head
        while (curr?.next != null){
            if (curr.next?.value == element){
                curr.next = curr.next?.next
                if (curr.next == null){
                    tail = curr
                }
                _size--
                return true
            }
            curr = curr.next
        }
        return false
    }

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var curr = head
            override fun hasNext(): Boolean {
                return curr != null
            }

            override fun next(): Int {
                if (!hasNext()){
                    throw NoSuchElementException()
                }
                var value = curr!!.value
                curr = curr!!.next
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