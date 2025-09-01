package behavioral.interpreter

// Terminal Expression
class Number(private val x: String) : Expression {
    override fun interpret(context: Context): Int = context.get(x)

}