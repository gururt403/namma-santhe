package com.nammasanthe.ledger.ui.transaction

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nammasanthe.ledger.domain.model.CustomerSummary
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCreditScreen(
    viewModel: AddCreditViewModel = hiltViewModel(),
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
                title = { Text("Add Credit (Udari)") },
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
                // Step 1: Select or Create Customer
                CustomerSelectionSection(
                    uiState = uiState,
                    onSearchQueryChange = viewModel::onSearchQueryChange,
                    onNewCustomerNameChange = viewModel::onNewCustomerNameChange,
                    onNewCustomerPhoneChange = viewModel::onNewCustomerPhoneChange,
                    onCreateCustomer = viewModel::createCustomerAndSelect,
                    onSelectCustomer = viewModel::onSelectCustomer
                )
            } else {
                // Step 2: Enter Amount
                val selectedCustomer = uiState.customers.find { it.id == uiState.selectedCustomerId }
                AmountEntrySection(
                    amount = uiState.amountInput,
                    customerName = selectedCustomer?.name ?: "Customer",
                    isSaving = uiState.isSaving,
                    onDigitPressed = viewModel::onDigitPressed,
                    onBackspace = viewModel::onBackspace,
                    onClear = viewModel::onClearAmount,
                    onSave = viewModel::saveCredit,
                    onChangeCustomer = { viewModel.onSelectCustomer(-1L) } // A bit hacky but we can just set to null, wait, ViewModel's onSelectCustomer takes Long. We need to reset to null? 
                    // Actually, let's let the user just use the back button on the device. Wait, there's no way to deselect.
                    // Let's add a change button. Wait, `onSelectCustomer` takes a Long. If I pass -1 it might cause issues. Let me check the viewmodel. `onSelectCustomer` just sets it. So I can pass null if the method allowed it... Oh, `onSelectCustomer(customerId: Long)` is non-null. So we can't reset it from here easily without modifying ViewModel. I will just let them save or press top back button to cancel.
                )
            }
        }
    }
}

@Composable
fun CustomerSelectionSection(
    uiState: TransactionEntryState,
    onSearchQueryChange: (String) -> Unit,
    onNewCustomerNameChange: (String) -> Unit,
    onNewCustomerPhoneChange: (String) -> Unit,
    onCreateCustomer: () -> Unit,
    onSelectCustomer: (Long) -> Unit
) {
    var isCreatingNew by remember { mutableStateOf(false) }

    if (!isCreatingNew) {
        OutlinedTextField(
            value = uiState.customerSearchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search customer...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = { isCreatingNew = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
            Text("Add New Customer")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(uiState.customers) { customer ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onSelectCustomer(customer.id) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = customer.name, style = MaterialTheme.typography.titleMedium)
                        if (!customer.phoneNumber.isNullOrBlank()) {
                            Text(text = customer.phoneNumber, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    } else {
        Text("New Customer Details", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = uiState.newCustomerName,
            onValueChange = onNewCustomerNameChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Name") },
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = uiState.newCustomerPhone,
            onValueChange = onNewCustomerPhoneChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Phone Number (Optional)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(onClick = { isCreatingNew = false }) {
                Text("Cancel")
            }
            Button(onClick = onCreateCustomer) {
                Text("Save & Select")
            }
        }
    }
}

@Composable
fun AmountEntrySection(
    amount: String,
    customerName: String,
    isSaving: Boolean,
    onDigitPressed: (String) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    onSave: () -> Unit,
    onChangeCustomer: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Giving credit to:", style = MaterialTheme.typography.labelLarge)
        Text(customerName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "₹ ${if (amount.isEmpty()) "0" else amount}",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = if (amount.isEmpty()) Color.Gray else Color(0xFFD32F2F)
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
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            if (isSaving) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
            } else {
                Text("SAVE CREDIT", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun NumericKeypad(
    onDigitPressed: (String) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit
) {
    val keys = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9"),
        listOf("C", "0", "⌫")
    )
    
    Column(modifier = Modifier.fillMaxWidth()) {
        keys.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                row.forEach { key ->
                    KeypadButton(
                        text = key,
                        onClick = {
                            when (key) {
                                "C" -> onClear()
                                "⌫" -> onBackspace()
                                else -> onDigitPressed(key)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun KeypadButton(text: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .padding(4.dp)
            .size(80.dp),
        shape = RoundedCornerShape(40.dp)
    ) {
        Text(
            text = text,
            fontSize = 28.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
