package structural.flyweight

// Flyweight Class
class RoboticDog(private var type: String, private var sprite: Sprite): IRobot {
    override fun display(x: Int, y: Int) {
        println("For $this $type, show sprite at $x and $y coordinate")
    }
}