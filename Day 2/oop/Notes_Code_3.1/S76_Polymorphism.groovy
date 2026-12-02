// S76_Polymorphism.groovy
// Polymorphism: code written for a general type works with every subtype,
// and each object runs ITS OWN version of the method.

class PaymentMethod {
    BigDecimal amount
    BigDecimal fee() { 0.00 }
    String label() { getClass().simpleName }
}
class CardPayment extends PaymentMethod {
    BigDecimal fee() { (amount * 0.015).setScale(2, java.math.RoundingMode.HALF_UP) }   // 1.5%
}
class BankTransfer extends PaymentMethod {
    BigDecimal fee() { amount >= 1000 ? 0.00 : 0.35 }                                  // flat fee
}
class CashPayment extends PaymentMethod {
    BigDecimal fee() { 0.00 }
    String label() { 'Cash (counted twice)' }
}

// One list of the GENERAL type, holding objects of different subtypes
List<PaymentMethod> payments = [new CardPayment(amount: 120.00), new BankTransfer(amount: 640.00),
                                new BankTransfer(amount: 1250.00), new CashPayment(amount: 45.50)]

// This loop never asks which subtype it has: each object answers for itself
for (p in payments) {
    println "${p.label().padRight(21)} ${p.amount.toString().padLeft(8)}  fee ${p.fee()}"
}
println "total fees: ${payments.sum { it.fee() }}"

// Adding a new payment type needs a new class, not changes to the loop above
class VoucherPayment extends PaymentMethod { BigDecimal fee() { 0.10 } }
payments << new VoucherPayment(amount: 20.00)
println "with voucher: ${payments.sum { it.fee() }}"
