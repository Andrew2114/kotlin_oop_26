package org.example.stack

import org.example.list.CustomArrayList

class ArrayListStack : Stack {
    private var list = CustomArrayList(10)

    override fun push(value: Int) {
        list.add(value)
    }

    override fun pop(): Int {
        if (isEmpty) throw IllegalStateException("Stack is empty")
        val value = list.get(list.size - 1)

        val newList = CustomArrayList(list.size-1)
        for (i in 0 until list.size-1){
            newList.add(list.get(i))
        }
        list = newList

        return value
    }

    override fun peek(): Int {
        if (isEmpty) throw IllegalStateException("Stack is empty")
        return list.get(list.size - 1)
    }

    override val isEmpty: Boolean
        get() = list.size == 0

    override fun add(element: Int) = list.add(element)
    override fun get(index: Int): Int = list.get(index)
    override fun set(index: Int, value: Int) = list.set(index, value)
    override fun addFirst(element: Int) = list.addFirst(element)
    override fun remove(element: Int): Boolean = list.remove(element)
    override fun indexOf(element: Int): Int = list.indexOf(element)
    override val size: Int get() = list.size
    override fun iterator(): Iterator<Int> = list.iterator()
}