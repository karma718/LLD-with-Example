package behavioral.iterator

//Concrete Iterator
class BookIterator(private val list: List<Book>, val predicate: (Book) -> Boolean = { it.name.startsWith("K")}) : Iterator<Book> {
    private var index: Int = 0
    override fun hasNext(): Boolean {
        while (index < list.size && !predicate(list[index])) {
            index++
        }
        return index < list.size
    }

    override fun next(): Book {
        return if (hasNext()) {
            list[index++]
        } else throw RuntimeException("No more element available")
    }
}