package behavioral.memento

import javax.naming.ConfigurationException


fun main() {
    val careTaker = ConfigurationCareTaker()
    val originator = Configuration(5, 10)
    val snapshot1 = originator.createMemento()
    careTaker.add(snapshot1)
    originator.height = 7
    originator.width = 12

    val snapshot2 = originator.createMemento()
    careTaker.add(snapshot2)

    originator.height = 9
    originator.width = 14
    val a: MutableList<String> = mutableListOf()

    //Undo
    val restoreMemento = careTaker.undo()
    println("On Undo...$restoreMemento")

    originator.restoreMemento(restoreMemento)

    println(" Original is updated to height: ${originator.height} and width: ${originator.width}")

}