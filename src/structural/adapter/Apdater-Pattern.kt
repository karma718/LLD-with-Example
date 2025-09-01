package structural.adapter

// Adaptee Interface
interface WeightMachine {
    fun getWeightInPound(): Int
}

//Adaptee Implementation
class WeightMachineForBabies : WeightMachine {
    override fun getWeightInPound(): Int {
        return 28
    }
}

// Adapter/Target Interface
interface WeightMachineAdapter{
    fun getWeightInKg(): Double
}

//Adapter
class WeightMachineAdapterImpl(private var weightMachine: WeightMachine): WeightMachineAdapter {
    override fun getWeightInKg(): Double {
        return weightMachine.getWeightInPound() * 0.45
    }
}

//Client
fun main() {

    val weightMachine = WeightMachineForBabies()
    val weightMachineAdapter = WeightMachineAdapterImpl(weightMachine)
    weightMachineAdapter.getWeightInKg()
    println("weight in kg is ${weightMachineAdapter.getWeightInKg()}")
}