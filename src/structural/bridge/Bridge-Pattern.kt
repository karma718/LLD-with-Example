package structural.bridge

interface TurnOn {
    fun turnOn()
}

class TurnOnUsingRemote: TurnOn {
    override fun turnOn() {
        println("Press the red button on remote")
    }
}

class TurnOnUsingTVButton: TurnOn {
    override fun turnOn() {
        println("Press the arrow button on TV back side")
    }
}

//Client
fun main(){

    //Concrete Implementor 1
    val remote = BasicRemote(TurnOnUsingRemote())
    //Concrete Implementor 2
    val advanceRemote = AdvanceRemote()
    val sonyTV = SonyTV(remote)
    sonyTV.turnOn()
}