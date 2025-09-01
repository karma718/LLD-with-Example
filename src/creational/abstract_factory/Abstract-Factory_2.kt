import java.lang.reflect.Type

interface DeviceConnect{
    fun onConnect()
}
class UsbConnect: DeviceConnect {
    override fun onConnect() {

    }
}
class BleConnect: DeviceConnect {
    override fun onConnect() {

    }
}

interface DeviceDisconnect{
    fun onDisconnect()
}

class UsbDisconnect: DeviceDisconnect {
    override fun onDisconnect() {

    }
}
class BleDisconnect: DeviceDisconnect {
    override fun onDisconnect() {

    }
}

interface DeviceFactory{
    fun connect(): DeviceConnect
    fun disconnect(): DeviceDisconnect
}

object UsbFactory: DeviceFactory {
    override fun connect(): DeviceConnect {
        return UsbConnect()
    }

    override fun disconnect(): DeviceDisconnect {
      return UsbDisconnect()
    }
}
object BleFactory: DeviceFactory {
    override fun connect(): DeviceConnect {
        return BleConnect()
    }

    override fun disconnect(): DeviceDisconnect {
       return BleDisconnect()
    }

}

enum class DeviceType {
    Ble, Usb
}
fun main() {
    val type = DeviceType.Usb
    val factory = when(type){
        DeviceType.Usb -> UsbFactory
        DeviceType.Ble -> BleFactory
    }
    val connect = factory.connect()
    val disconnect = factory.disconnect()
    connect.onConnect()
    disconnect.onDisconnect()
}




