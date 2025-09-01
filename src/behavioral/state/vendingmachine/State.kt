package behavioral.state.vendingmachine


//State Interface
interface State {
    @Throws(Exception::class)
    fun pressInsertCoin(vendingMachine: VendingMachines)
    @Throws(Exception::class)
    fun insertCoin(vendingMachine: VendingMachines, coin: Int)
    @Throws(Exception::class)
    fun pressSelectButton(vendingMachine: VendingMachines)
    @Throws(Exception::class)
    fun pressItemCode(vendingMachine: VendingMachines, code: Int)
    @Throws(Exception::class)
    fun pressCancel(vendingMachine: VendingMachines)
    @Throws(Exception::class)
    fun refundCoin(vendingMachine: VendingMachines, balance: Int)
    @Throws(Exception::class)
    fun dispenseItem(vendingMachine: VendingMachines)
}