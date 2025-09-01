package behavioral.visitor

class Triangle : Shape {
    private var _a: Int = 0
    var a: Int
        get() = _a
        set(value) {
            _a = value
        }

    private var _b: Int = 0
    var b: Int
        get() = _b
        set(value) { _b = value}

    private var _c: Int = 0
    var c: Int
        get() = _c
        set(value) { _c = value}

    override fun accept(shapeVisitor: ShapeVisitor) {
        shapeVisitor.visit(this)
    }
}