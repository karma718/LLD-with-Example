package behavioral.templatemethod

//Abstract class which contains Template Method
abstract class ReportGenerator {

    protected abstract fun fetchData(): List<String>
    protected abstract fun processData(data: List<String>): String
    protected abstract fun exportData(report: String)
    //Hook Method(Optional) : One of the Key Approach for Sometimes-Common Methods
    protected open fun logData(processedData: String) {
        println("processed data is logged: \n$processedData")
    }


    //Template Method
    fun generateReport() {
        val data = fetchData()
        val processedData = processData(data)
        logData(processedData)
        exportData(processedData)
    }
}