package behavioral.command

import java.util.ArrayDeque

// Invoker
class RemoteController() {

    private var commandArray = ArrayDeque<ICommand>()
    private var iCommand: ICommand? = null
    fun setCommand(iCommand: ICommand) {
        this.iCommand = iCommand
        commandArray.add(iCommand)
    }

    fun pressButton() {
        iCommand?.execute()
    }

    fun undo(){
      if(commandArray.isNotEmpty()){
          val iCommand = commandArray.removeLast()
          iCommand.undo()
      }
    }

}

fun main() {
    val airConditioner = AirConditioner()
    val remoteController = RemoteController()
    remoteController.setCommand(TurnOnAC(airConditioner))
    remoteController.pressButton()
    remoteController.setCommand(TurnOffAC(airConditioner))
    remoteController.pressButton()
    remoteController.undo()
}