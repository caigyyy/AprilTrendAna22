package com.example.apriltrendana.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme
import com.example.apriltrendana.viewmodel.AuthSignUpViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@Composable
fun SignUpScreen(
    viewModel: AuthSignUpViewModel,
    onClose: () -> Unit,
    onGoLogin: () -> Unit,
    onSuccess: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()
    var showDobPicker by remember { mutableStateOf(false) }

    if (showDobPicker) {
        DobPickerDialog(
            initialSelectedMillis = parseIsoDobToMillis(ui.dateOfBirth) ?: defaultDobPickerMillis(),
            onDismiss = { showDobPicker = false },
            onConfirm = { millis ->
                viewModel.onDob(millisToIsoDob(millis))
                showDobPicker = false
            },
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Create your account",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                )
                OutlinedTextField(
                    value = ui.firstName,
                    onValueChange = viewModel::onFirstName,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("First Name") },
                    singleLine = true,
                    isError = ui.firstNameError != null,
                    supportingText = { ui.firstNameError?.let { Text(it) } },
                )
                OutlinedTextField(
                    value = ui.lastName,
                    onValueChange = viewModel::onLastName,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Last Name") },
                    singleLine = true,
                    isError = ui.lastNameError != null,
                    supportingText = { ui.lastNameError?.let { Text(it) } },
                )
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = ui.dateOfBirth,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Date of Birth") },
                        singleLine = true,
                        placeholder = { Text("Tap to choose date") },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Filled.DateRange,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                        isError = ui.dobError != null,
                        supportingText = { ui.dobError?.let { Text(it) } },
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) { showDobPicker = true },
                    )
                }
                OutlinedTextField(
                    value = ui.email,
                    onValueChange = viewModel::onEmail,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = ui.emailError != null,
                    supportingText = { ui.emailError?.let { Text(it) } },
                )
                OutlinedTextField(
                    value = ui.password,
                    onValueChange = viewModel::onPassword,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = ui.passwordError != null,
                    supportingText = { ui.passwordError?.let { Text(it) } },
                )
                ui.formError?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.submit(onSuccess) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !ui.isLoading,
                ) {
                    if (ui.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp,
                        )
                    } else {
                        Text("Sign Up")
                    }
                }
                TextButton(onClick = onGoLogin, modifier = Modifier.fillMaxWidth()) {
                    Text("Already have an account? Login")
                }
            }
        }
        IconButton(
            onClick = onClose,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(start = 4.dp, top = 32.dp),
        ) {
            Icon(Icons.Default.Close, contentDescription = "Close")
        }
    }
}

private fun millisToIsoDob(utcMillis: Long): String {
    return Instant.ofEpochMilli(utcMillis)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .format(DateTimeFormatter.ISO_LOCAL_DATE)
}

private fun parseIsoDobToMillis(iso: String): Long? {
    if (iso.isBlank()) return null
    return try {
        LocalDate.parse(iso.trim(), DateTimeFormatter.ISO_LOCAL_DATE)
            .atStartOfDay(ZoneOffset.UTC)
            .toInstant()
            .toEpochMilli()
    } catch (_: Exception) {
        null
    }
}

private fun defaultDobPickerMillis(): Long {
    return LocalDate.now(ZoneOffset.UTC)
        .minusYears(25)
        .atStartOfDay(ZoneOffset.UTC)
        .toInstant()
        .toEpochMilli()
}

@Composable
private fun DobPickerDialog(
    initialSelectedMillis: Long,
    onDismiss: () -> Unit,
    onConfirm: (Long) -> Unit,
) {
    val context = LocalContext.current
    DisposableEffect(Unit) {
        val zone = ZoneOffset.UTC
        val initial = Instant.ofEpochMilli(initialSelectedMillis)
            .atZone(zone)
            .toLocalDate()
            .let { d ->
                val today = LocalDate.now(zone)
                when {
                    d.isAfter(today) -> today
                    d.year < 1900 -> LocalDate.of(1900, 1, 1)
                    else -> d
                }
            }
        val dialog = DatePickerDialog(
            context,
            { _, year, monthIndex, dayOfMonth ->
                val picked = LocalDate.of(year, monthIndex + 1, dayOfMonth)
                val today = LocalDate.now(zone)
                if (picked.year >= 1900 && !picked.isAfter(today)) {
                    val millis = picked.atStartOfDay(zone).toInstant().toEpochMilli()
                    onConfirm(millis)
                }
            },
            initial.year,
            initial.monthValue - 1,
            initial.dayOfMonth,
        )
        dialog.datePicker.maxDate = System.currentTimeMillis()
        dialog.datePicker.minDate = LocalDate.of(1900, 1, 1)
            .atStartOfDay(zone)
            .toInstant()
            .toEpochMilli()
        dialog.setOnDismissListener { onDismiss() }
        dialog.show()
        onDispose {
            dialog.dismiss()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpPreview() {
    AprilTrendAnaTheme {
        Text("Preview uses runtime ViewModel")
    }
}
