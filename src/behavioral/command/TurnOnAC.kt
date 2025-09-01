package behavioral.command

//Command Concrete Interface
class TurnOnAC(private var airConditioner: AirConditioner): ICommand {
    override fun execute() {
        println("Turn On AC Command execute")
        airConditioner.turnOn()
    }

    override fun undo() {
      println("Undo previous action of AC Turn On")
        airConditioner.turnOff()
    }
}