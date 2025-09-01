package behavioral.chainofresponsibility

class DefaultLogger: Logger(null) {
    override fun log(logLevel: LogLevel, message: String) {
       println("UNHANDLED: $message")
    }
}