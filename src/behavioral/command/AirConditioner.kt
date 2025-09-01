package behavioral.command

//Receiver
class AirConditioner {
    private var temperature: Int = 0
    fun turnOn(){
        println("Turn on the AC")
    }
    fun turnOff(){
        println("Turn off the AC")
    }
    fun setTemperature(temp: Int){
        this.temperature = temp
        println("New temperature is $temperature")
    }
}