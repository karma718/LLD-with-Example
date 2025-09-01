package behavioral.strategy

//Context
open class SVehicle(private val driveStrategy: DriveStrategy){
    fun drive(){
        driveStrategy.drive()
    }
}

//Strategy Interface
interface DriveStrategy{
    fun drive()
}

//Concrete Strategy
class FastDrive: DriveStrategy {
    override fun drive() {
        println("Drive the vehicle fast")
    }
}
//Concrete Strategy
class SteadyDrive: DriveStrategy {
    override fun drive() {
        println("Drive the vehicle steadily")
    }
}

//Concrete Strategy
class RashDrive: DriveStrategy {
    override fun drive() {
        println("Drive the vehicle rashly")
    }
}

// Child Class of Context
class SportyVeh: SVehicle(RashDrive())

class PremiumVeh: SVehicle(FastDrive())

class StandardVeh: SVehicle(SteadyDrive())

fun main() {
    val sportyVeh = SportyVeh()
    sportyVeh.drive()
    val premiumVeh = PremiumVeh()
    premiumVeh.drive()
}