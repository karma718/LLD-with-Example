package behavioral.chainofresponsibility

// Concrete Handler
class DebugLogger(logger: Logger? = null) : Logger(logger) {
    override fun log(logLevel: LogLevel, message: String) {
        if (logLevel == LogLevel.DEBUG) {
            println("DEBUG: $message")
        } else next(logLevel, message)
    }

}