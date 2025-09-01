package behavioral.templatemethod

class CSVGenerator: ReportGenerator() {
    override fun fetchData(): List<String> {
        return listOf("CSV Row 1", "CSV Row 2")
    }

    override fun processData(data: List<String>): String {
       return data.joinToString(separator = ",")
    }

    override fun logData(processedData: String) {
        println("New Logged Data for CSV: \n$processedData")
    }
    override fun exportData(report: String) {
        println("Exporting CSV Report:\n$report")
    }
}