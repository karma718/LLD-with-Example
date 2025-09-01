package behavioral.chainofresponsibility

//Abstract Class Handler
abstract class Logger(private var logger: Logger?) {

    fun setNext(nextLogger: Logger): Logger{
        this.logger = nextLogger
        return nextLogger
    }
    abstract fun log(logLevel: LogLevel, message: String)

    protected fun next(logLevel: LogLevel, message: String){
        logger?.log(logLevel, message)
    }

}