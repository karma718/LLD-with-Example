package structural.bridge

class BasicRemote(private var turnOnBy: TurnOn): Remote {

    override fun turnOn() {
        turnOnBy.turnOn()
     //  println("Turn on tv using basic remote")
    }

    override fun turnOff() {
        println("Turn off tv using basic remote")
    }

    override fun setChannel(channelNo: Int) {
        println("Set channel no : $channelNo")
    }
}