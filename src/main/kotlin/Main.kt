package ru.netology

val monthTransferLimit = 600_000
val dailyTransferLimit = 150_000

fun main() {

    var prevTransactionAmount = 0
    val transactionAmount = 150_000

    val payment1 = makePayment(transactionAmount, "Mastercard", prevTransactionAmount)
    if (payment1 != -1) {
        prevTransactionAmount = payment1
    }
    val payment2 = makePayment(transactionAmount, "Mastercard", prevTransactionAmount)
    if (payment2 != -1) {
        prevTransactionAmount = payment2
    }
    val payment3 = makePayment(transactionAmount, "Mastercard", prevTransactionAmount)
    if (payment3 != -1) {
        prevTransactionAmount = payment3
    }
    val payment4 = makePayment(transactionAmount, "Mastercard", prevTransactionAmount)
    if (payment4 != -1) {
        prevTransactionAmount = payment4
    }
    val payment5 = makePayment(transactionAmount, "Mastercard", prevTransactionAmount)
    if (payment5 != -1) {
        prevTransactionAmount = payment5
    }


}


fun makePayment(transactionAmount: Int, cardType: String = "Мир", prevTransactionAmount: Int = 0): Int {
    if (transactionAmount > dailyTransferLimit) {
        println("Превышен суточный лимит-  $dailyTransferLimit")
        return -1
    }
    if (prevTransactionAmount + transactionAmount > monthTransferLimit) {
        println("Превышен месячный лимит- $monthTransferLimit")
        return -1
    }

    val commission = when (cardType) {
        "Mastercard" -> {
            val isCommissioned = maxOf(prevTransactionAmount + transactionAmount - 75_000, 0)
            if (isCommissioned > 0) (isCommissioned * 0.006 + 20).toInt() else 0
        }

        "Visa" -> maxOf(transactionAmount * 0.0075, 35.00).toInt()
        "Мир" -> 0
        else -> 0
    }
    println("Перевод $transactionAmount одобрен. Комиссия для данного платежа- $commission")

    return prevTransactionAmount + transactionAmount
}