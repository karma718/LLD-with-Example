package behavioral.interpreter

// Non Terminal Expression
class Multiply(private val left: Expression, private val right: Expression): Expression {
    override fun interpret(context: Context): Int {
       return left.interpret(context) * right.interpret(context)
    }
}