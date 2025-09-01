package behavioral.state.vendingmachine


class VendingMachines {
    private val list: MutableList<ItemShelf> = mutableListOf()
    private var state: State = IdlesState()
    fun setState(state: State){
        this.state = state
    }

    private var selectedItemShelf: ItemShelf? = null

    fun setItem(itemShelf: ItemShelf){
        selectedItemShelf = itemShelf
    }
    fun getItemShelf(): ItemShelf? {
        return selectedItemShelf
    }

    private var coins: Int = 0
    fun resetCoins(){
        coins = 0
    }

    fun pressInsertCoin(){
        state.pressInsertCoin(this)
    }
    fun insertCoin(coin: Int){
        this.coins += coin
        state.insertCoin(this, this.coins)
    }
    fun chooseItem(){
        state.pressSelectButton(this)
    }

    fun pressItemCode(code: Int){
        state.pressItemCode(this, code)
    }

    fun dispenseItem(){
        state.dispenseItem(this)
    }

    fun refundRemaining(balance: Int){
        println("return amount is $balance")
    }

    fun getItemShelf(code: Int): ItemShelf{
        return list.find { it.code == code } ?: throw Exception("In valid code")
    }

    fun getBalance(itemShelf: ItemShelf): Int {
       return coins - itemShelf.items[0].amount
    }
    fun fillUpInventory(){
        var code: Int = 101
        for(i in 0 until 5){
            val items = mutableListOf<Item>()
            for(j in 0..4){
               items.add(Item(code, 10))
            }
            val itemShelf = ItemShelf(items, code)
            println("Inventory Shelf added is $itemShelf")
            list.add(itemShelf)
            code++
        }
    }

}

fun main() {
   try {
       val vendingMachine = VendingMachines()
       vendingMachine.fillUpInventory()

       //Valid
       vendingMachine.pressInsertCoin()
       vendingMachine.insertCoin(10)
       vendingMachine.chooseItem()
       val code = 101
       vendingMachine.pressItemCode(code)
       vendingMachine.dispenseItem()

   }catch (e: Exception){
       println(e.message)
   }
}