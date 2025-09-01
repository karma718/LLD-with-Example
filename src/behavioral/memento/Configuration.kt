package behavioral.memento

//Originator
class Configuration(var height: Int, var width: Int) {
    fun createMemento(): ConfigurationMemento {
        return ConfigurationMemento(height, width)
    }

    fun restoreMemento(memento: ConfigurationMemento) {
        this.height = memento.height
        this.width = memento.width
    }


}