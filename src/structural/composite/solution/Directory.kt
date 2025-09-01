package structural.composite.solution

//Composite
import java.util.ArrayList

class Directory(private val name: String): FileSystem {
    private var list: ArrayList<FileSystem> = arrayListOf()

    fun add(fileSystem: FileSystem){
        list.add(fileSystem)
    }
    override fun ls() {
        println("Directory name is $name")
        list.forEach {
            it.ls()
        }
    }
}