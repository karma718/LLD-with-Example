package behavioral.templatemethod

class PdfGenerator : ReportGenerator() {
    override fun fetchData(): List<String> {
        return listOf("PDF-1", "PDF-2")
    }

    override fun processData(data: List<String>): String {
        return data.joinToString(separator = "\n") { "Processed : $it" }
    }

    override fun exportData(report: String) {
        println("Export PDF as: \n$report")
    }
}