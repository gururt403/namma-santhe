package com.nammasanthe.ledger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nammasanthe.ledger.ui.navigation.AppNavGraph
import com.nammasanthe.ledger.ui.theme.NammaSantheLedgerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammaSantheLedgerTheme {
                AppNavGraph()
            }
        }
    }
}
