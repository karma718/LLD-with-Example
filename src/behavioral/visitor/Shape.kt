package behavioral.visitor

//Element Interface
interface Shape {
    fun accept(shapeVisitor: ShapeVisitor)
}