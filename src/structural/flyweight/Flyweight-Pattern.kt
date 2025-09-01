package structural.flyweight

import java.lang.Exception

//Client
fun main() {

    var x = 0
    var y = 0
    for (i in 0 until 100) {
        try {
            val type = if (i % 2 == 0) "HUMANOID" else if (i == 15) "NONE" else "ROBOTIC_DOG"
            val iRobot = RobotFactory.create(type)
            iRobot.display(x + i, y + i)
        } catch (e: Exception) {
            println(e.message)
        }
    }
}