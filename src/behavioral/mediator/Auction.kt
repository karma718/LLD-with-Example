package behavioral.mediator

//Concrete Mediator
class Auction: AuctionMediator {
    private val list: MutableList<Colleague> = mutableListOf()

    override fun addBidder(bidder: Colleague) {
        list.add(bidder)
    }

    override fun placeBid(bidder: Colleague, amount: Int) {
         list.forEach {
             if(bidder != it){
                 it.receiveBidNotification(amount)
             }
         }
    }
}