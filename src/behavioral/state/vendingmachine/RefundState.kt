package behavioral.state.vendingmachine

class RefundState: State {
    override fun pressInsertCoin(vendingMachine: VendingMachines) {
        throw Exception("")
    }

    override fun insertCoin(vendingMachine: VendingMachines, coin: Int) {
        throw Exception("")
    }

    override fun pressSelectButton(vendingMachine: VendingMachines) {
        throw Exception("")
    }

    override fun pressItemCode(vendingMachine: VendingMachines, code: Int) {
        throw Exception("")
    }

    override fun pressCancel(vendingMachine: VendingMachines) {
        throw Exception("")
    }

    override fun refundCoin(vendingMachine: VendingMachines, balance: Int) {
        println("Start Refund..")
        vendingMachine.refundRemaining(balance)
        vendingMachine.resetCoins()
        vendingMachine.setState(IdlesState())
    }

    override fun dispenseItem(vendingMachine: VendingMachines) {
        throw Exception("")
    }
}