package behavioral.visitor

class Dimension : ShapeVisitor {
    override fun visit(circle: Circle) {
        circle.radius = 5
        println("Set radius to ${circle.radius}")
    }

    override fun visit(rectangle: Rectangle) {
        rectangle.length = 2
        rectangle.width = 5
        println("Set length to ${rectangle.length}")
        println("Set width to ${rectangle.width}")
    }

    override fun visit(triangle: Triangle) {
        triangle.a = 2
        triangle.b = 3
        triangle.c = 4
        println("Set a: ${triangle.a}, b: ${triangle.b}, c: ${triangle.c}")
    }
}