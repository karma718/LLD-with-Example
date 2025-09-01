package behavioral.state.vendingmachine


class SelectionState: State {
    override fun pressInsertCoin(vendingMachine: VendingMachines) {
       throw Exception("")
    }

    override fun insertCoin(vendingMachine: VendingMachines, coin: Int) {
        throw Exception("")
    }

    override fun pressSelectButton(vendingMachine: VendingMachines) {
        return
    }
    override fun pressItemCode(vendingMachine: VendingMachines, code: Int) {
        println("Press the code of the item $code")
        val itemShelf = vendingMachine.getItemShelf(code)
        vendingMachine.setItem(itemShelf)
        val balance = vendingMachine.getBalance(itemShelf)
        if(balance >= 0 ){
            vendingMachine.setState(DispenseState())
        }else {
            vendingMachine.setState(IdlesState())
            print("Insufficient balance")
        }
    }

    override fun pressCancel(vendingMachine: VendingMachines) {
        println("Cancel dispense")
        vendingMachine.setState(RefundState())
    }

    override fun refundCoin(vendingMachine: VendingMachines,  balance: Int) {
        throw Exception("")
    }

    override fun dispenseItem(vendingMachine: VendingMachines) {
       throw Exception("")
    }
}