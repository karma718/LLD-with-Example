package behavioral.chainofresponsibility

// Concrete Handler
class InfoLogger(logger: Logger? = null) : Logger(logger) {
    override fun log(logLevel: LogLevel, message: String) {
        if(logLevel == LogLevel.INFO){
            println("Info: $message")
        }else {
            next(logLevel, message)
        }
    }
}