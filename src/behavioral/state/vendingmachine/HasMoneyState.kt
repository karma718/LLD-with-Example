package behavioral.state.vendingmachine


class HasMoneyState: State {
    override fun pressInsertCoin(vendingMachine: VendingMachines) {
      return
    }

    override fun insertCoin(vendingMachine: VendingMachines, coin: Int) {
        println("Insert new coin is $coin")
       // vendingMachine.insertCoin(coin)
    }

    override fun pressSelectButton(vendingMachine: VendingMachines) {
        vendingMachine.setState(SelectionState())
    }

    override fun pressItemCode(vendingMachine: VendingMachines, code: Int) {
        throw Exception("Please click on Select button")
    }

    override fun pressCancel(vendingMachine: VendingMachines) {
       println("Press Cancel ..")
        vendingMachine.setState(RefundState())
    }

    override fun refundCoin(vendingMachine: VendingMachines, balance: Int) {
        vendingMachine.setState(RefundState())
    }

    override fun dispenseItem(vendingMachine: VendingMachines) {
        throw Exception("")
    }
}