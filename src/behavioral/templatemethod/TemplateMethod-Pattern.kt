package behavioral.templatemethod

fun main() {
    val reportGenerator = PdfGenerator()
    reportGenerator.generateReport()

    val csvGenerator = CSVGenerator()
    csvGenerator.generateReport()
}