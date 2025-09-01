package creational

// Factory of factories

interface Vehicle {
    fun comfortLevel(): Level
}

enum class Level {
    Luxury, Executive
}

enum class VehicleType(category: VehicleCategory) {
    Mercedez(VehicleCategory.LuxuryType),
    BMW(VehicleCategory.LuxuryType),
    Tata(VehicleCategory.ExecutiveType),
    Maruti(VehicleCategory.ExecutiveType);

    enum class VehicleCategory {
        LuxuryType, ExecutiveType
    }
}

class Mercedez : Vehicle {
    override fun comfortLevel(): Level {
        return Level.Luxury
    }
}

class Maruti : Vehicle {
    override fun comfortLevel(): Level {
        return Level.Executive
    }
}

class BMW : Vehicle {
    override fun comfortLevel(): Level {
        return Level.Luxury
    }
}

class Tata : Vehicle {
    override fun comfortLevel(): Level {
        return Level.Executive
    }
}

object ExecutiveFactory : VehicleFactory {
    override fun create(type: VehicleType): Vehicle {
        return when (type) {
            VehicleType.Tata -> Tata()
            VehicleType.Maruti -> Maruti()
            else -> throw IllegalArgumentException("Wrong input type for vehicle")
        }
    }
}

interface VehicleFactory {
    fun create(type: VehicleType): Vehicle
}

object LuxuryFactory : VehicleFactory {
    override fun create(type: VehicleType): Vehicle {
        return when (type) {
            VehicleType.Mercedez -> Mercedez()
            VehicleType.BMW -> BMW()
            else -> throw IllegalArgumentException("Wrong input type for vehicle")
        }
    }
}



