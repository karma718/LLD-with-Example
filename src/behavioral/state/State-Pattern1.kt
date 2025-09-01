package behavioral.state


// State Interface - defines operations available in each state
interface VendingMachineState {
    fun insertCoin(context: VendingMachine, amount: Double)
    fun selectProduct(context: VendingMachine, productCode: String)
    fun dispenseProduct(context: VendingMachine)
    fun cancelTransaction(context: VendingMachine)
    fun returnChange(context: VendingMachine)
    fun getStateName(): String
}

// Product data class
data class Product(
    val code: String,
    val name: String,
    val price: Double,
    var quantity: Int
)

// Context Class - Vending Machine
class VendingMachine {
    private var currentState: VendingMachineState = IdleState()
    private var insertedAmount: Double = 0.0
    private var selectedProduct: Product? = null
    private val inventory = mutableMapOf<String, Product>()
    private val validCoins = listOf(0.25, 0.50, 1.0, 2.0, 5.0) // Valid coin denominations

    init {
        initializeInventory()
    }

    private fun initializeInventory() {
        inventory["A1"] = Product("A1", "Coca Cola", 2.50, 10)
        inventory["A2"] = Product("A2", "Pepsi", 2.50, 8)
        inventory["A3"] = Product("A3", "Water", 1.50, 15)
        inventory["B1"] = Product("B1", "Chips", 3.00, 12)
        inventory["B2"] = Product("B2", "Cookies", 2.75, 6)
        inventory["B3"] = Product("B3", "Candy Bar", 2.25, 20)
        inventory["C1"] = Product("C1", "Nuts", 4.00, 5)
        inventory["C2"] = Product("C2", "Gum", 1.00, 25)
        inventory["C3"] = Product("C3", "Mints", 1.25, 18)
    }

    // State management
    fun setState(state: VendingMachineState) {
        val oldState = currentState.getStateName()
        currentState = state
        val newState = currentState.getStateName()
        if (oldState != newState) {
            println("🔄 State: $oldState → $newState")
        }
    }

    // Public interface - delegates to current state
    fun insertCoin(amount: Double) = currentState.insertCoin(this, amount)
    fun selectProduct(productCode: String) = currentState.selectProduct(this, productCode)
    fun dispenseProduct() = currentState.dispenseProduct(this)
    fun cancelTransaction() = currentState.cancelTransaction(this)
    fun returnChange() = currentState.returnChange(this)

    // Helper methods for states
    fun addToInsertedAmount(amount: Double) {
        insertedAmount += amount
        println("💰 Added $${String.format("%.2f", amount)} | Total: $${String.format("%.2f", insertedAmount)}")
    }

    fun isValidCoin(amount: Double): Boolean = validCoins.contains(amount)

    fun getProduct(productCode: String): Product? = inventory[productCode]

    fun isProductAvailable(productCode: String): Boolean {
        val product = inventory[productCode]
        return product != null && product.quantity > 0
    }

    fun setSelectedProduct(product: Product) {
        selectedProduct = product
        println("🎯 Selected: ${product.name} - $${String.format("%.2f", product.price)}")
    }

    fun hasSufficientAmount(): Boolean {
        return selectedProduct?.let { insertedAmount >= it.price } ?: false
    }

    fun calculateChange(): Double {
        return selectedProduct?.let { insertedAmount - it.price } ?: insertedAmount
    }

    fun decrementProductQuantity() {
        selectedProduct?.let { product ->
            inventory[product.code] = product.copy(quantity = product.quantity - 1)
        }
    }

    fun resetTransaction() {
        insertedAmount = 0.0
        selectedProduct = null
        println("🔄 Transaction reset")
    }

    fun getInsertedAmount() = insertedAmount
    fun getSelectedProduct() = selectedProduct

    fun displayStatus() {
        println("\n" + "=".repeat(50))
        println("🏪 VENDING MACHINE STATUS")
        println("=".repeat(50))
        println("Current State: ${currentState.getStateName()}")
        println("Inserted Amount: $${String.format("%.2f", insertedAmount)}")
        selectedProduct?.let {
            println("Selected Product: ${it.name} ($${String.format("%.2f", it.price)})")
        } ?: println("Selected Product: None")
        println("=".repeat(50))
    }

    fun displayInventory() {
        println("\n📦 INVENTORY")
        println("-".repeat(40))
        inventory.values.sortedBy { it.code }.forEach { product ->
            val status = if (product.quantity > 0) "✅" else "❌"
            println("${product.code}: ${product.name} - $${String.format("%.2f", product.price)} | Qty: ${product.quantity} $status")
        }
        println("-".repeat(40))
    }
}

// State 1: Idle State - waiting for coins
class IdleState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        if (context.isValidCoin(amount)) {
            println("💰 Coin accepted!")
            context.addToInsertedAmount(amount)
            context.setState(CoinInsertedState())
        } else {
            println("❌ Invalid coin denomination. Coin returned.")
            println("💡 Valid coins: $0.25, $0.50, $1.00, $2.00, $5.00")
        }
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        println("❌ Please insert coins first")
    }

    override fun dispenseProduct(context: VendingMachine) {
        println("❌ No transaction in progress")
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("❌ No transaction to cancel")
    }

    override fun returnChange(context: VendingMachine) {
        println("❌ No change to return")
    }

    override fun getStateName() = "IDLE"
}

// State 2: Coin Inserted State - coins added, waiting for selection
class CoinInsertedState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        if (context.isValidCoin(amount)) {
            println("💰 Additional coin accepted!")
            context.addToInsertedAmount(amount)
            // Stay in same state
        } else {
            println("❌ Invalid coin denomination. Coin returned.")
            println("💡 Valid coins: $0.25, $0.50, $1.00, $2.00, $5.00")
        }
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        val product = context.getProduct(productCode)

        when {
            product == null -> {
                println("❌ Invalid product code: $productCode")
            }
            !context.isProductAvailable(productCode) -> {
                println("❌ Product '${product.name}' is out of stock")
            }
            context.getInsertedAmount() < product.price -> {
                println("❌ Insufficient funds. Need $${String.format("%.2f", product.price - context.getInsertedAmount())} more")
                context.setSelectedProduct(product)
            }
            else -> {
                context.setSelectedProduct(product)
                println("✅ Product selected! Processing...")
                context.setState(ProductSelectedState())
            }
        }
    }

    override fun dispenseProduct(context: VendingMachine) {
        println("❌ Please select a product first")
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("🔄 Transaction cancelled")
        val refund = context.getInsertedAmount()
        if (refund > 0) {
            println("💵 Refunding $${String.format("%.2f", refund)}")
        }
        context.resetTransaction()
        context.setState(IdleState())
    }

    override fun returnChange(context: VendingMachine) {
        println("❌ Complete purchase first")
    }

    override fun getStateName() = "COIN_INSERTED"
}

// State 3: Product Selected State - product chosen, ready to dispense
class ProductSelectedState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        if (context.isValidCoin(amount)) {
            println("💰 Additional coin accepted!")
            context.addToInsertedAmount(amount)
            // Stay in same state - might help with exact change
        } else {
            println("❌ Invalid coin denomination. Coin returned.")
        }
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        println("❌ Product already selected. Complete current transaction first.")
    }

    override fun dispenseProduct(context: VendingMachine) {
        val product = context.getSelectedProduct()

        if (product == null) {
            println("❌ No product selected")
            context.setState(CoinInsertedState())
            return
        }

        if (!context.hasSufficientAmount()) {
            val needed = product.price - context.getInsertedAmount()
            println("❌ Insufficient funds. Need $${String.format("%.2f", needed)} more")
            return
        }

        if (!context.isProductAvailable(product.code)) {
            println("❌ Product became unavailable")
            context.setState(CoinInsertedState())
            return
        }

        println("🏭 Dispensing ${product.name}...")
        context.setState(DispensingState())
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("🔄 Transaction cancelled")
        val refund = context.getInsertedAmount()
        if (refund > 0) {
            println("💵 Refunding $${String.format("%.2f", refund)}")
        }
        context.resetTransaction()
        context.setState(IdleState())
    }

    override fun returnChange(context: VendingMachine) {
        println("❌ Complete purchase first")
    }

    override fun getStateName() = "PRODUCT_SELECTED"
}

// State 4: Dispensing State - product being dispensed
class DispensingState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        println("❌ Transaction in progress. Please wait.")
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        println("❌ Transaction in progress. Please wait.")
    }

    override fun dispenseProduct(context: VendingMachine) {
        val product = context.getSelectedProduct()

        if (product == null) {
            println("❌ System error: No product to dispense")
            context.setState(IdleState())
            return
        }

        // Simulate dispensing process
        simulateDispensing(product)

        // Update inventory
        context.decrementProductQuantity()
        println("✅ ${product.name} dispensed successfully!")

        // Check if change is needed
        val change = context.calculateChange()
        if (change > 0) {
            context.setState(ReturningChangeState())
        } else {
            println("🎉 Transaction completed successfully!")
            context.resetTransaction()
            context.setState(IdleState())
        }
    }

    private fun simulateDispensing(product: Product) {
        println("⚙️ Preparing ${product.name}...")
        Thread.sleep(500)
        println("📦 Item dropping...")
        Thread.sleep(500)
        println("🎁 Please collect your ${product.name}")
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("❌ Cannot cancel during dispensing")
    }

    override fun returnChange(context: VendingMachine) {
        println("❌ Dispensing in progress")
    }

    override fun getStateName() = "DISPENSING"
}

// State 5: Returning Change State - calculating and returning change
class ReturningChangeState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        println("❌ Transaction completing. Please wait for change.")
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        println("❌ Transaction completing. Please wait for change.")
    }

    override fun dispenseProduct(context: VendingMachine) {
        println("❌ Product already dispensed")
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("❌ Cannot cancel while returning change")
    }

    override fun returnChange(context: VendingMachine) {
        val change = context.calculateChange()

        if (change <= 0) {
            println("❌ No change to return")
            context.resetTransaction()
            context.setState(IdleState())
            return
        }

        println("💵 Calculating change: $${String.format("%.2f", change)}")
        simulateChangeReturn(change)

        println("🎉 Transaction completed successfully!")
        context.resetTransaction()
        context.setState(IdleState())
    }

    private fun simulateChangeReturn(amount: Double) {
        println("🪙 Dispensing change...")
        Thread.sleep(500)

        // Simulate breaking down change into coins
        var remaining = amount
        val coinTypes = listOf(5.0, 2.0, 1.0, 0.50, 0.25)

        for (coinValue in coinTypes) {
            val count = (remaining / coinValue).toInt()
            if (count > 0) {
                println("   ${count} x $${String.format("%.2f", coinValue)} coin${if (count > 1) "s" else ""}")
                remaining -= count * coinValue
                remaining = String.format("%.2f", remaining).toDouble() // Handle floating point precision
            }
        }

        Thread.sleep(500)
        println("💰 Please collect your change: $${String.format("%.2f", amount)}")
    }

    override fun getStateName() = "RETURNING_CHANGE"
}

// Out of Order State - for maintenance or errors
class OutOfOrderState : VendingMachineState {
    override fun insertCoin(context: VendingMachine, amount: Double) {
        println("❌ Machine is out of order. Coin returned.")
    }

    override fun selectProduct(context: VendingMachine, productCode: String) {
        println("❌ Machine is out of order")
    }

    override fun dispenseProduct(context: VendingMachine) {
        println("❌ Machine is out of order")
    }

    override fun cancelTransaction(context: VendingMachine) {
        println("❌ Machine is out of order")
    }

    override fun returnChange(context: VendingMachine) {
        println("❌ Machine is out of order")
    }

    override fun getStateName() = "OUT_OF_ORDER"
}

// Demo function showing various scenarios
fun demonstrateVendingMachine() {
    println("🏪 VENDING MACHINE STATE PATTERN DEMO")

    val machine = VendingMachine()
    machine.displayInventory()
    machine.displayStatus()

    println("\n--- Scenario 1: Successful Purchase ---")
    machine.insertCoin(2.0)
    machine.insertCoin(1.0) // Total: $3.00
    machine.selectProduct("B1") // Chips: $3.00
    machine.dispenseProduct()
    machine.displayStatus()

    println("\n--- Scenario 2: Purchase with Change ---")
    machine.insertCoin(5.0) // $5.00
    machine.selectProduct("A3") // Water: $1.50
    machine.dispenseProduct()
    machine.returnChange() // Should return $3.50
    machine.displayStatus()

    println("\n--- Scenario 3: Insufficient Funds ---")
    machine.insertCoin(1.0) // $1.00
    machine.selectProduct("B2") // Cookies: $2.75 (need $1.75 more)
    machine.insertCoin(2.0) // Total: $3.00
    machine.selectProduct("B2") // Now sufficient
    machine.dispenseProduct()
    machine.returnChange() // Should return $0.25

    println("\n--- Scenario 4: Invalid Operations ---")
    machine.selectProduct("A1") // No coins inserted
    machine.insertCoin(0.75) // Invalid coin
    machine.insertCoin(2.0) // Valid coin
    machine.selectProduct("X1") // Invalid product code
    machine.displayStatus()

    println("\n--- Scenario 5: Transaction Cancellation ---")
    machine.cancelTransaction() // Cancel and get refund
    machine.displayStatus()

    println("\n--- Scenario 6: Out of Stock ---")
    machine.insertCoin(5.0)
    // First, let's buy all remaining cookies to make them out of stock
    val cookiesProduct = machine.getProduct("B2")
    cookiesProduct?.let {
        // Simulate buying all cookies (for demo purposes)
        it.quantity = 0
    }
    machine.selectProduct("B2") // Should show out of stock
    machine.cancelTransaction()

    println("\n--- Final Inventory Check ---")
    machine.displayInventory()
    machine.displayStatus()

    println("\n🎉 Vending machine demo completed!")
}

// Alternative: State Factory Pattern
object VendingMachineStateFactory {
    fun createIdleState() = IdleState()
    fun createCoinInsertedState() = CoinInsertedState()
    fun createProductSelectedState() = ProductSelectedState()
    fun createDispensingState() = DispensingState()
    fun createReturningChangeState() = ReturningChangeState()
    fun createOutOfOrderState() = OutOfOrderState()
}

// Interactive CLI for testing (bonus)
fun interactiveVendingMachine() {
    val machine = VendingMachine()

    println("🏪 Interactive Vending Machine")
    println("Commands: insert [amount], select [code], dispense, cancel, change, status, inventory, quit")

    while (true) {
        print("\n> ")
        val input = readlnOrNull()?.trim()?.split(" ") ?: break

        when (input[0].lowercase()) {
            "insert" -> {
                if (input.size > 1) {
                    input[1].toDoubleOrNull()?.let { machine.insertCoin(it) }
                        ?: println("❌ Invalid amount")
                } else println("❌ Usage: insert [amount]")
            }
            "select" -> {
                if (input.size > 1) {
                    machine.selectProduct(input[1].uppercase())
                } else println("❌ Usage: select [product-code]")
            }
            "dispense" -> machine.dispenseProduct()
            "cancel" -> machine.cancelTransaction()
            "change" -> machine.returnChange()
            "status" -> machine.displayStatus()
            "inventory" -> machine.displayInventory()
            "quit" -> break
            else -> println("❌ Unknown command")
        }
    }
}

fun main() {
    demonstrateVendingMachine()

    // Uncomment to try interactive mode
    // println("\n" + "=".repeat(50))
    // interactiveVendingMachine()
}

/*
🔑 Key Features Demonstrated:

1. **Complex State Transitions**:
   - Idle → CoinInserted → ProductSelected → Dispensing → ReturningChange → Idle
   - Various error states and edge cases

2. **Real-world Business Logic**:
   - Inventory management
   - Change calculation
   - Valid coin denominations
   - Product availability checks

3. **Error Handling**:
   - Invalid coins, products, insufficient funds
   - Out of stock scenarios
   - Transaction cancellation

4. **State-Specific Behavior**:
   - Each state handles the same operations differently
   - Proper state transitions based on conditions

5. **Extensibility**:
   - Easy to add new states (OutOfOrderState shown)
   - State factory pattern for better management

Benefits over Traditional Approach:
- No complex nested if-else statements
- Each state is self-contained and testable
- Easy to add new states without modifying existing code
- Clear separation of concerns
- Maintainable and readable code

This vending machine example shows how the State pattern handles
complex real-world scenarios with multiple states and transitions.
*/