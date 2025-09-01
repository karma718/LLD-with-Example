package behavioral.state.vendingmachine


class IdlesState: State {
    override fun pressInsertCoin(vendingMachine: VendingMachines) {
        println("Click on Insert Coin")
        vendingMachine.setState(HasMoneyState())
    }

    override fun insertCoin(vendingMachine: VendingMachines, coin: Int) {
        throw Exception("Please click on insert coin button")
    }

    override fun pressSelectButton(vendingMachine: VendingMachines) {
        throw Exception("")
    }
    override fun pressItemCode(vendingMachine: VendingMachines, code: Int) {
        throw Exception("Please insert coin.")

    }

    override fun pressCancel(vendingMachine: VendingMachines) {
        throw Exception("Please insert coin")

    }

    override fun refundCoin(vendingMachine: VendingMachines, balance: Int) {
        throw Exception("Please insert coin")

    }

    override fun dispenseItem(vendingMachine: VendingMachines) {
        throw Exception("Please insert coin")
    }
}