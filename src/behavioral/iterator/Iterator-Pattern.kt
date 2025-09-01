package behavioral.iterator

fun main() {

    val list = mutableListOf(
        Book("Karma", 10),
        Book("Dawa", 20),
        Book("Migmar", 30),
        Book("Komkey", 40),
        Book("Gyalpo", 50)
    )
    val bookCollection = BookCollection(list)

    val iterator = bookCollection.createIterator()
    val iterator2 = bookCollection.createIterator()
    println("Iterator Start")
    while (iterator.hasNext()){
        val book = iterator.next()
        println("Book is $book")
    }
    while (iterator2.hasNext()){
        val book = iterator.next()
        println("Book is $book")
    }


}