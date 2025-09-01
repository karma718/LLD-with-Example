package behavioral.mediator

fun main() {
    val auctionMediator = Auction()

    val colleague1 = Bidder(auctionMediator)
    val colleague2 = Bidder(auctionMediator)

    colleague1.placeBid(1000)
    colleague2.placeBid(1500)


}