package structural.flyweight

//Flyweight Factory
object RobotFactory {

    private var cache: HashMap<String, IRobot?> = hashMapOf()

    fun create(type: String): IRobot {
        return if (cache.containsKey(type)) {
            cache[type] as IRobot
        } else {
            var iRobot: IRobot = when (type) {
                "HUMANOID" -> {
                    val sprite = Sprite()
                    Humanoid(type, sprite)
                }
                "ROBOTIC_DOG" -> {
                    val sprite = Sprite()
                    RoboticDog(type, sprite)
                }
                else -> throw Exception("Invalid type of Robot")
            }

            cache[type] = iRobot
            iRobot
        }
    }
}