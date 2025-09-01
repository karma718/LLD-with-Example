package behavioral.interpreter

//Abstract Expression
interface Expression {
    fun interpret(context: Context): Int
}