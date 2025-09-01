package behavioral.chainofresponsibility

fun main() {
    val logger = InfoLogger()
        logger.setNext(DebugLogger())
        .setNext(ErrorLogger())
        .setNext(DefaultLogger())

    logger.log(LogLevel.DEBUG, "This is Debugging...")
    logger.log(LogLevel.INFO, "This is Info collection...")
    logger.log(LogLevel.ERROR, "Error debugging...")
}