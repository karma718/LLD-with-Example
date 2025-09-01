package behavioral.mediator

//Mediator Interface/Abstract
interface AuctionMediator {
    fun addBidder(bidder: Colleague)
    fun placeBid(bidder: Colleague, amount: Int)
}