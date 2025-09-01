// Example 2

//Abstract Component
interface BasePizza {
    fun getCost(): Int;
}

//Concrete Component
class Magherita() : BasePizza {
    override fun getCost(): Int {
        return 120;
    }
}

//Abstract Decorator
abstract class PizzaDecorator() : BasePizza

//Concrete Decorator 1
class ExtraCheese (private val pizza: BasePizza) : PizzaDecorator() {
    override fun getCost(): Int {
        return pizza.getCost() + 5
    }
}
//Concrete Decorator 2
class Mushroom private constructor(private val pizza: BasePizza) : PizzaDecorator(){

    companion object {
        fun getInstance(pizza: BasePizza): Mushroom{
            return Mushroom(pizza)
        }
    }

    override fun getCost(): Int {
        return pizza.getCost() + 30
    }

}

//Client
fun main() {
   val pizza = Mushroom.getInstance(ExtraCheese(Magherita()))
    println("Cost for pizza is ${pizza.getCost()}")
}
