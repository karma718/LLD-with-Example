package behavioral.iterator

// Iterator Interface
interface Iterator<T> {
    fun hasNext(): Boolean
    fun next(): T
}