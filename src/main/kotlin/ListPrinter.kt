package org.example

import org.example.list.CustomArrayList

object ListPrinter {
    fun printList(list: CustomList){
        for (element in list){
            print("$element")
        }
    }
}