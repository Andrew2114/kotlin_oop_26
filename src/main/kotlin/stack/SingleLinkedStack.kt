package org.example.stack

import org.example.list.SingleLinkedList


class SingleLinkedStack : SingleLinkedList(), Stack {

    override fun push(value: Int) {
        add(value)
    }

    override fun pop(): Int {
        if (isEmpty) throw IllegalStateException("Stack is empty")
        val value = peek()

        if (size == 1){
            head = null
            tail = null
        }
        else {
            var curr = head
            for (i in 0 until size -2){
                curr = curr?.next
            }
            curr?.next = null
            tail = curr
        }
        _size--
        return value
    }

    override fun peek(): Int {
        if (isEmpty) throw IllegalStateException("Stack is empty")
        return get(size-1)
    }

    override val isEmpty: Boolean
        get() = size == 0
}