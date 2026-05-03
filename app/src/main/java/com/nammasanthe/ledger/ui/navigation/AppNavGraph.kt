package com.nammasanthe.ledger.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nammasanthe.ledger.ui.home.HomeScreen
import com.nammasanthe.ledger.ui.ledger.CustomerLedgerScreen
import com.nammasanthe.ledger.ui.summary.DailySummaryScreen
import com.nammasanthe.ledger.ui.transaction.AddCreditScreen
import com.nammasanthe.ledger.ui.transaction.RecordPaymentScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToAddCredit = { navController.navigate(Screen.AddCredit.route) },
                onNavigateToRecordPayment = { navController.navigate(Screen.RecordPayment.route) },
                onNavigateToCustomerLedger = { customerId ->
                    navController.navigate(Screen.CustomerLedger.createRoute(customerId))
                },
                onNavigateToDailySummary = { navController.navigate(Screen.DailySummary.route) }
            )
        }
        
        composable(Screen.AddCredit.route) {
            AddCreditScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.RecordPayment.route) {
            RecordPaymentScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.DailySummary.route) {
            DailySummaryScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.CustomerLedger.route,
            arguments = listOf(navArgument("customerId") { type = NavType.LongType })
        ) {
            CustomerLedgerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
