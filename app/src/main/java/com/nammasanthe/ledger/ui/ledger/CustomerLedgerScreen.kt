package com.nammasanthe.ledger.ui.ledger

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nammasanthe.ledger.domain.model.TransactionType
import com.nammasanthe.ledger.util.CurrencyFormatter
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerLedgerScreen(
    viewModel: CustomerLedgerViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.customerName.ifBlank { "Ledger" }) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (uiState.errorMessage != null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(uiState.errorMessage ?: "Unknown error")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                CustomerSummaryHeader(
                    customerName = uiState.customerName,
                    customerPhone = uiState.customerPhone,
                    pendingBalance = uiState.pendingBalance,
                    onSendReminder = {
                        sendWhatsAppReminder(context, uiState.customerName, uiState.customerPhone, uiState.pendingBalance)
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Transaction History",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.items, key = { it.id }) { item ->
                        LedgerRowItem(item)
                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun CustomerSummaryHeader(
    customerName: String,
    customerPhone: String?,
    pendingBalance: Double,
    onSendReminder: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Pending Balance", style = MaterialTheme.typography.labelMedium)
            
            val balanceColor = if (pendingBalance > 0) Color(0xFFD32F2F) else if (pendingBalance < 0) Color(0xFF388E3C) else MaterialTheme.colorScheme.onPrimaryContainer
            Text(
                text = CurrencyFormatter.format(pendingBalance),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = balanceColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onSendReminder,
                modifier = Modifier.fillMaxWidth(),
                enabled = !customerPhone.isNullOrBlank() && pendingBalance > 0,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)) // WhatsApp Green
            ) {
                Icon(Icons.Default.Message, contentDescription = null, modifier = Modifier.padding(end = 8.dp), tint = Color.White)
                Text("Send WhatsApp Reminder", color = Color.White)
            }
        }
    }
}

@Composable
fun LedgerRowItem(item: LedgerItemUi) {
    val isCredit = item.type == TransactionType.CREDIT
    val amountColor = if (isCredit) Color(0xFFD32F2F) else Color(0xFF388E3C)
    
    val formatter = SimpleDateFormat("dd MMM yy, hh:mm a", Locale.getDefault())
    val dateString = formatter.format(Date(item.timestamp))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = if (isCredit) "Given Credit" else "Received Payment",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = amountColor
            )
            Text(
                text = dateString,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = CurrencyFormatter.format(item.amount),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = amountColor
            )
            Text(
                text = "Bal: ${CurrencyFormatter.format(item.runningBalance)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun sendWhatsAppReminder(context: Context, name: String, phone: String?, balance: Double) {
    if (phone.isNullOrBlank()) return
    
    val message = "Hi $name, you have a pending amount of ${CurrencyFormatter.format(balance)}. Please pay when possible."
    
    // Format phone number to international format if not already
    val formattedPhone = if (phone.startsWith("+")) phone else "+91$phone"
    
    val url = "https://api.whatsapp.com/send?phone=$formattedPhone&text=${Uri.encode(message)}"
    
    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse(url)
    }
    
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // WhatsApp not installed or error
    }
}
