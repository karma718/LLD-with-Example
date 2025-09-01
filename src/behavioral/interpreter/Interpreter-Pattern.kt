package behavioral.interpreter

fun main() {
    val context = Context()
    context.put("a", 2)
    context.put("b", 3)
    context.put("c", 7)
    context.put("d", 11)


    val expression = Add(
        Multiply(
            Number("a"),
            Number("b")
        ),
        Multiply(
            Number("c"),
            Number("d")
        )
    )

    val result = expression.interpret(context)

    println("result of given expression is $result")
}