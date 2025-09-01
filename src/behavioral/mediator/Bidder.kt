package behavioral.mediator

//Concrete Colleague
class Bidder(private val auctionMediator: AuctionMediator): Colleague {
    init {
        auctionMediator.addBidder(this)
    }
    override fun placeBid(amount: Int) {
        println("auction new bid is $amount from $this")
       auctionMediator.placeBid(this, amount)
    }

    override fun receiveBidNotification(amount: Int) {
        println("$this : Received a new bid of amount: $amount")
    }
}