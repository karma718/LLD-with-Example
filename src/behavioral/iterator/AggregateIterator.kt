package behavioral.iterator

//Aggregate Iterator
interface AggregateIterator<T> {
    fun createIterator(): Iterator<T>
}