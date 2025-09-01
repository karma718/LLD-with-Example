package behavioral.visitor


fun main() {
    val circle = Circle()
    val rectangle = Rectangle()
    val triangle = Triangle()

    val list = listOf(circle, rectangle, triangle)

    val dimension = Dimension()
    val drawVisitor = DrawVisitor()

    list.forEach {
        it.accept(dimension)
        it.accept(drawVisitor)
    }
}