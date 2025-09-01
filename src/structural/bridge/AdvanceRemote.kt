package structural.bridge

//Implementation of Implementor
class AdvanceRemote: Remote {
    override fun turnOn() {
        println("Turn on TV using advance remote")
    }

    override fun turnOff() {
        println("Turn off TV using advance remote")
    }

    override fun setChannel(channelNo: Int) {
        println("Set channel : $channelNo using advance remote")
    }
}