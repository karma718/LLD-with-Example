

interface Shape{
    fun draw()
}

class Circle : Shape{
    override fun draw() {
        println("Draw a circle")
    }
}

class Rectangle: Shape{
    override fun draw() {
        println("Draw a rectangle")
    }
}

class Square: Shape {
    override fun draw() {
        println("Draw a square")
    }
}

enum class SHAPE_TYPE {
    CIRCLE, RECTANGLE, SQUARE
}
object ShapeFactory {
    fun getShape(type: SHAPE_TYPE): Shape =  when(type){
        SHAPE_TYPE.CIRCLE -> Circle()
        SHAPE_TYPE.RECTANGLE -> Rectangle()
        SHAPE_TYPE.SQUARE -> Square()
    }
}

fun main(){
    val circle = ShapeFactory.getShape(SHAPE_TYPE.CIRCLE)
    circle.draw()
    val rectangle = ShapeFactory.getShape(SHAPE_TYPE.RECTANGLE)
    rectangle.draw()
}




