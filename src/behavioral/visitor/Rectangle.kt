package behavioral.visitor

class Rectangle : Shape {

    private var _length: Int = 0
    var length: Int
        get() = _length
        set(value) {
            _length = value
        }

    private var _width: Int = 0
    var width: Int
        get() = _width
        set(value) {
            _width = value
        }

    override fun accept(shapeVisitor: ShapeVisitor) {
        shapeVisitor.visit(this)
    }
}