package com.leeweeder.finlog.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.leeweeder.finlog.ui.accounts.AccountOperation

@Composable
internal fun BottomAppBar(
    confirmButton: ConfirmButton
) {
    FlexibleBottomAppBar(
        horizontalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.End)
    ) {
        if (accountOperation == AccountOperation.Edit) {
            TextButton(
                onClick = {
                    isDeleteConfirmationDialogVisible = true
                },
                colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) { Text("Delete") }
        }
        Button(
            onClick = confirmButton.action
        ) {
            Text(confirmButton.label)
        }
    }
}

internal data class ConfirmButton(
    val label: String,
    val action: () -> Unit
)