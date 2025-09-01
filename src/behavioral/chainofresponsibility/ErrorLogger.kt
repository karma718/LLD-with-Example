package behavioral.chainofresponsibility

// Concrete Handler
class ErrorLogger(logger: Logger? = null) : Logger(logger) {
    override fun log(logLevel: LogLevel, message: String) {
        if (logLevel == LogLevel.ERROR) {
            println("ERROR: $message")
        } else next(logLevel, message)
    }
}