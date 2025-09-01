package behavioral.memento


class ConfigurationCareTaker {
  private val history: MutableList<ConfigurationMemento> = mutableListOf()

  fun add(memento: ConfigurationMemento) {
    history.add(memento)
    println("new snap shot added is $memento")
  }

  fun undo(): ConfigurationMemento {
    return history.last()
  }
}