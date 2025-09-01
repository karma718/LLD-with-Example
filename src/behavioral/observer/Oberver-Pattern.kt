package behavioral.observer

// Observable Interface
interface StockObservable{
    fun add(stockObserver: StockObserver)
    fun remove(stockObserver: StockObserver)
    fun notifyUser()
    fun setData(count: Int)
    fun getCount(): Int
}

//Observable Concrete Implementation
class IphoneObservable: StockObservable {
    private val observers: MutableList<StockObserver> = mutableListOf<StockObserver>()
    override fun add(stockObserver: StockObserver) {
        observers.add(stockObserver)
    }

    override fun remove(stockObserver: StockObserver) {
       observers.remove(stockObserver)
    }

    override fun notifyUser() {
        observers.forEach {
            it.update()
        }
    }

    private var count: Int = 0
    override fun setData(count: Int) {
      if(this.count == 0 && count > 0){
          notifyUser()
      }
        this.count = count
    }

    override fun getCount() = this.count
}

//Observer Interface
interface StockObserver{
    fun update()
}

class EmailObserver(private val emailId: String, private val observable: StockObservable): StockObserver {
    override fun update() {
        sendEmailToUser()
    }

    private fun sendEmailToUser() {
        println("Send email to $emailId and new count is ${observable.getCount()}")
    }

}
class MobileObserver(private val mobile: Long, private val observable: StockObservable): StockObserver {
    override fun update() {
        sendMsgOnMobile()
    }

    private fun sendMsgOnMobile() {
        println("Send notification is sent to $mobile and new count is ${observable.getCount()}")
    }
}

fun main() {
    val iphoneObservable = IphoneObservable()
    val observable1 = MobileObserver(9986040924, iphoneObservable)
    val observable2 = EmailObserver("xyz@abc.com", iphoneObservable)

    iphoneObservable.add(observable1)
    iphoneObservable.add(observable2)

    iphoneObservable.setData(10)
    iphoneObservable.setData(0)
    iphoneObservable.setData(100)
}