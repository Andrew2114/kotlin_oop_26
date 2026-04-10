package org.example.list

import org.example.CustomList


class CustomArrayList(startSize: Int) : CustomList {
    var inner = IntArray(startSize)
    private var currSize: Int = 0

    override fun add(element: Int) {
        if (currSize == inner.size) {
            val newSize = if (inner.size == 0) 1 else inner.size * 2
            resize(newSize)
        }
        inner[currSize] = element
        currSize++
    }

    override fun get(index: Int): Int {
        if (index !in 0 until currSize) {
            throw IndexOutOfBoundsException("Index $index out of bounds for size $currSize")
        }
        return inner[index]
    }

    override fun set(index: Int, value: Int) {
        if (index !in 0 until currSize) {
            throw IndexOutOfBoundsException("Index $index out of bounds for size $currSize")
        }
        inner[index] = value
    }

    override fun addFirst(element: Int) {
        // Для простоты можно реализовать через вставку в начало
        val newInner = IntArray(inner.size + 1)
        newInner[0] = element
        for (i in 0 until currSize) {
            newInner[i + 1] = inner[i]
        }
        inner = newInner
        currSize++
    }

    override fun remove(element: Int): Boolean {
        val index = indexOf(element)
        if (index == -1) return false

        for (i in index until currSize - 1) {
            inner[i] = inner[i + 1]
        }
        currSize--
        return true
    }

    override fun indexOf(element: Int): Int {
        for (i in 0 until currSize) {
            if (inner[i] == element) return i
        }
        return -1
    }

    override val size: Int get() = currSize

    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var index = 0
            override fun hasNext(): Boolean = index < currSize
            override fun next(): Int {
                if (!hasNext()) throw NoSuchElementException()
                return get(index++)
            }
        }
    }

    private fun resize(newSize: Int) {
        val arr = IntArray(newSize)
        for (i in 0 until currSize) {
            arr[i] = inner[i]
        }
        inner = arr
    }

    companion object {
        fun customArrayListOf(vararg items: Int) =
            items.fold(CustomArrayList(items.size)) { list, item ->
                list.also { it.add(item) }
            }
    }
}