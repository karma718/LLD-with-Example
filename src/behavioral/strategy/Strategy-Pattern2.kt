package behavioral.strategy

//Strategy Interface
interface PaymentStrategy {
    fun pay(amount: Double)
}

//Concrete Strategy
class CreditCardPayment : PaymentStrategy {
    override fun pay(amount: Double) {
        println("Pay using credit card")
    }
}

class UPIPayment : PaymentStrategy {
    override fun pay(amount: Double) {
        println("Pay using UPI")
    }
}

class CashPayment : PaymentStrategy {
    override fun pay(amount: Double) {
        println("Pay using cash")
    }
}

//Context
class Payment(private var paymentStrategy: PaymentStrategy) {
    fun set(paymentStrategy: PaymentStrategy){
        this.paymentStrategy = paymentStrategy
    }
    fun pay() {
        paymentStrategy?.pay(100.0)
    }
}

fun main() {
    val payment = Payment(CreditCardPayment())
    payment.pay()
    payment.set(CashPayment())
    payment.pay()
}