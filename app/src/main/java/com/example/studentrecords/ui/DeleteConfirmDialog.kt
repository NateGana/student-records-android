package com.example.studentrecords.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import android.content.res.Configuration
import com.example.studentrecords.ui.theme.StudentRecordsTheme

@Composable
fun DeleteConfirmDialog(
    studentName: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete student?") },
        text = { Text("Delete $studentName? This cannot be undone.") },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Delete", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Preview(name = "Light")
@Composable
private fun DeleteConfirmDialogLightPreview() {
    StudentRecordsTheme(darkTheme = false) {
        DeleteConfirmDialog(studentName = "Juan Dela Cruz", onConfirm = {}, onDismiss = {})
    }
}

@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DeleteConfirmDialogDarkPreview() {
    StudentRecordsTheme(darkTheme = true) {
        DeleteConfirmDialog(studentName = "Juan Dela Cruz", onConfirm = {}, onDismiss = {})
    }
}