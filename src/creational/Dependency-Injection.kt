package creational


interface Engine {
    fun start()
    fun noOfStroke(): Int
}

class FourWheelEngine: Engine {
    override fun start() {
        println("start engine")
    }
    override fun noOfStroke(): Int = 2
}

class FourWheeler(var engine: Engine){
    fun start(){
        engine.start()
    }
}

