package structural.bridge

// (Refined Abstraction) Abstraction Implementation Class
class SonyTV(private var remote: Remote): TV {
    override fun turnOn() {
        remote.turnOn()
    }

    override fun turnOff() {
        remote.turnOff()
    }

    override fun tuneChannel(channelNo: Int) {
        remote.setChannel(channelNo)
    }
}