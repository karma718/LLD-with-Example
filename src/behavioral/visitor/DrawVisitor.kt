package behavioral.visitor

class DrawVisitor : ShapeVisitor {
    override fun visit(circle: Circle) {
        println("Draw the circle of radius: ${circle.radius} = ${3.14 * circle.radius * circle.radius}")
    }

    override fun visit(rectangle: Rectangle) {
        println("Draw a rectangle of length ${rectangle.length} and width ${rectangle.width} = ${rectangle.length * rectangle.width}")
    }

    override fun visit(triangle: Triangle) {
        println("Draw a triangle of a: ${triangle.a}, b: ${triangle.b}, c: ${triangle.c}")
    }
}