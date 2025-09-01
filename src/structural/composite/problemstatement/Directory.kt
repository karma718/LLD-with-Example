package structural.composite.problemstatement

import java.util.ArrayList

class Directory(private var name: String) {

    private var list: ArrayList<Any> = arrayListOf()

    fun add(item: Any){
        list.add(item)
    }
    fun ls(){
        println("Directory name is $name")
        list.forEach {
            if(it is File){
                it.ls()
            }else if( it is Directory){
                 it.ls()
            }
        }
    }
}