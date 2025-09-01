package behavioral.visitor

class Circle: Shape {
    private var _radius: Int = 0

    var radius
        get() = _radius
        set(value) {
          _radius = value
        }

    override fun accept(shapeVisitor: ShapeVisitor) {
        shapeVisitor.visit(this)
    }
}