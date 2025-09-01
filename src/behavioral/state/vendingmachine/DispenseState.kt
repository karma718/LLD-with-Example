package behavioral.state.vendingmachine


class DispenseState: State {
    override fun pressInsertCoin(vendingMachine: VendingMachines) {
       throw Exception("Invalid action to press insert coin")
    }

    override fun insertCoin(vendingMachine: VendingMachines, coin: Int) {
        throw Exception("Invalid action to insert coin")
    }

    override fun pressSelectButton(vendingMachine: VendingMachines) {
        throw Exception("Item already selected")
    }
    override fun pressItemCode(vendingMachine: VendingMachines, code: Int) {
        throw Exception("Item code already entered")
    }

    override fun pressCancel(vendingMachine: VendingMachines) {
        throw Exception("Item in dispatch mode. Cannot perform cancel now.")
    }

    override fun refundCoin(vendingMachine: VendingMachines, balance: Int) {
       vendingMachine.setState(RefundState())
    }

    override fun dispenseItem(vendingMachine: VendingMachines) {
        val itemShelf = vendingMachine.getItemShelf()
        println("dispense the item $itemShelf")
        if(itemShelf?.items?.isNotEmpty() == true){
            itemShelf?.items?.removeAt(0)
            vendingMachine.setState(RefundState())
        }else
            vendingMachine.setState(IdlesState())
    }
}