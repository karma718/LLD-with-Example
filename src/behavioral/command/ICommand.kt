package behavioral.command

//Command Interface
interface ICommand {
    fun execute()
    fun undo()
}