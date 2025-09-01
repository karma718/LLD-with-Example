package behavioral.command

class TurnOffAC(private var airConditioner: AirConditioner): ICommand {
    override fun execute() {
        println("Turn off AC Command execute")
        airConditioner.turnOff()
    }

    override fun undo() {
        println("Undo previous action of Turn off AC Command")
        airConditioner.turnOn()
    }
}