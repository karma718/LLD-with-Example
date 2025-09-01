package creational

fun main() {
    val userProfile = UserProfile.Builder()
        .setName("Karma")
        .setAge(35)
        .setHeight(170)
        .build()

    println(userProfile)

}

//Without Director
data class UserProfile(val name: String, val age: Int, val height: Int) {

    class Builder {
        private var name: String = ""
        private var age: Int = 0
        private var height: Int = 0

        fun setName(name: String) = apply {
            this.name = name
        }

        fun setAge(age: Int) = apply {
            this.age = age
        }

        fun setHeight(height: Int) = apply {
            this.height = height
        }

        fun build() = UserProfile(name, age, height)
    }
}

//With Director
data class Car(val wheels: Int, val stroke: Int, val seats: Int)

interface Builder {
    fun build(): Car
}

class CarBuilder : Builder {
    private var wheels: Int = 0
    private var stroke: Int = 0
    private var seats: Int = 0
    fun setNoOfWheels(wheels: Int) = apply {
        this.wheels = wheels
    }

    fun setNoOfStroke(count: Int) = apply {
        this.stroke = count
    }

    fun setNoOfSeats(count: Int) = apply {
        this.seats = count
    }

    override fun build(): Car {
        return Car(wheels, stroke, seats)
    }
}

class Director {
    fun buildHatchBack(builder: CarBuilder): Car {
        return builder
            .setNoOfWheels(4)
            .setNoOfSeats(4)
            .setNoOfStroke(2)
            .build()
    }

    fun buildSedan(builder: CarBuilder): Car {
        return builder
            .setNoOfSeats(4)
            .setNoOfStroke(4)
            .setNoOfWheels(4).build()
    }
}







