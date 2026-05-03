package com.nammasanthe.ledger.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddCredit : Screen("add_credit")
    object RecordPayment : Screen("record_payment")
    object DailySummary : Screen("daily_summary")
    object CustomerLedger : Screen("customer_ledger/{customerId}") {
        fun createRoute(customerId: Long) = "customer_ledger/$customerId"
    }
}
