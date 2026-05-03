package com.nammasanthe.ledger.ui.transaction

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordPaymentScreen(
    viewModel: RecordPaymentViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is TransactionEntryEvent.Saved -> {
                    onNavigateBack()
                }
            }
        }
    }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            snackbarHostState.showSnackbar(it)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Record Payment") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (uiState.selectedCustomerId == null) {
                CustomerSelectionSection(
                    uiState = uiState,
                    onSearchQueryChange = viewModel::onSearchQueryChange,
                    onNewCustomerNameChange = viewModel::onNewCustomerNameChange,
                    onNewCustomerPhoneChange = viewModel::onNewCustomerPhoneChange,
                    onCreateCustomer = viewModel::createCustomerAndSelect,
                    onSelectCustomer = viewModel::onSelectCustomer
                )
            } else {
                val selectedCustomer = uiState.customers.find { it.id == uiState.selectedCustomerId }
                PaymentAmountEntrySection(
                    amount = uiState.amountInput,
                    customerName = selectedCustomer?.name ?: "Customer",
                    isSaving = uiState.isSaving,
                    onDigitPressed = viewModel::onDigitPressed,
                    onBackspace = viewModel::onBackspace,
                    onClear = viewModel::onClearAmount,
                    onSave = viewModel::savePayment
                )
            }
        }
    }
}

@Composable
fun PaymentAmountEntrySection(
    amount: String,
    customerName: String,
    isSaving: Boolean,
    onDigitPressed: (String) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Receiving payment from:", style = MaterialTheme.typography.labelLarge)
        Text(customerName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "₹ ${if (amount.isEmpty()) "0" else amount}",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = if (amount.isEmpty()) Color.Gray else Color(0xFF388E3C)
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        NumericKeypad(
            onDigitPressed = onDigitPressed,
            onBackspace = onBackspace,
            onClear = onClear
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = amount.isNotEmpty() && !isSaving,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C))
        ) {
            if (isSaving) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
            } else {
                Text("SAVE PAYMENT", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
