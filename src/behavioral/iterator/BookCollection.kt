package behavioral.iterator

//Concrete Aggregate
class BookCollection(private val  list: List<Book>) : AggregateIterator<Book> {

    fun getBookAt(i: Int): Book {
        return if (i < list.size) {
            list[i]
        } else throw IndexOutOfBoundsException("No book available at this position.")
    }

    override fun createIterator(): Iterator<Book> {
        return BookIterator(list)
    }
}