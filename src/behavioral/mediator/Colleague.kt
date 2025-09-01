package behavioral.mediator

// Colleague Interface
interface Colleague {
    fun placeBid(amount: Int)
    fun receiveBidNotification(amount: Int)
}