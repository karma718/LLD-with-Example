package structural.bridge

//Implementor
interface Remote {
    fun turnOn()
    fun turnOff()
    fun setChannel(channelNo: Int)
}