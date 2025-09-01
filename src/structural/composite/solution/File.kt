package structural.composite.solution

// Leaf (Node)
class File(private val name: String): FileSystem {
    override fun ls() {
        println("File name is $name")
    }
}