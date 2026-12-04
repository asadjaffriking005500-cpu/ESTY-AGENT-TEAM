package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.ApprovalEntity
import com.example.data.local.SettingEntity
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState

@Composable
fun ReportsScreen(
    state: EmpireUiState,
    onGenerateSnapshotReport: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("reports_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Executive Reports (SQLite)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                        Text("Snapshot reports built directly from local Room metrics.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    Button(
                        onClick = onGenerateSnapshotReport,
                        colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("New Snapshot")
                    }
                }
            }
        }

        items(state.reports, key = { it.id }) { report ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(report.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary, modifier = Modifier.weight(1f).padding(end = 8.dp))
                    StatusBadge(report.reportType, EmpireGoldTint, EmpireGold)
                }
                Spacer(Modifier.height(8.dp))
                Text(report.summaryText, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
        }
    }
}

@Composable
fun ApprovalCenterScreen(
    state: EmpireUiState,
    onResolveApproval: (ApprovalEntity, Boolean, String?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("approval_center_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireGold.copy(alpha = 0.45f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = EmpireGold)
                    Column {
                        Text("Human-in-the-Loop Approval Center", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                        Text(
                            "Zero-trust safety gate: publishing listings, changing prices, deleting products, or sending buyer replies requires explicit operator approval.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
                if (!state.securityPosture.sessionAuthenticated) {
                    Spacer(Modifier.height(8.dp))
                    StatusBadge("SESSION LOCKED — UNLOCK IN SETTINGS", EmpireCoralTint, EmpireCoral)
                }
            }
        }

        items(state.approvals, key = { it.id }) { item ->
            val riskColor = when (item.riskLevel) {
                "HIGH" -> EmpireCoral
                "MEDIUM" -> EmpireAmber
                else -> EmpireCyan
            }
            val statusColor = when (item.status) {
                "APPROVED" -> EmpireEmerald
                "REJECTED" -> EmpireCoral
                else -> EmpireGold
            }
            EmpireCard(borderColor = if (item.status == "PENDING") EmpireGold.copy(alpha = 0.5f) else NavyCardBorder) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        StatusBadge(item.actionType, EmpirePurpleGlow, EmpirePurpleBright)
                        StatusBadge("${item.riskLevel} RISK", riskColor.copy(alpha = 0.16f), riskColor)
                    }
                    StatusBadge(item.status, statusColor.copy(alpha = 0.16f), statusColor)
                }
                Spacer(Modifier.height(8.dp))
                Text(item.targetTitle, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(Modifier.height(4.dp))
                Text(item.payloadPreview, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(4.dp))
                Text("Requested by: ${item.requestedByAgentId}", style = MaterialTheme.typography.labelSmall, color = TextMuted)

                if (item.status == "PENDING") {
                    var note by remember(item.id) { mutableStateOf("") }
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it },
                        label = { Text("Operator Audit Note (Optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { onResolveApproval(item, true, note) },
                            colors = ButtonDefaults.buttonColors(containerColor = EmpireEmerald),
                            modifier = Modifier.minimumInteractiveComponentSize().testTag("approve_btn_${item.id}")
                        ) {
                            Text("Approve", color = NavyVoid)
                        }
                        OutlinedButton(
                            onClick = { onResolveApproval(item, false, note) },
                            border = BorderStroke(1.dp, EmpireCoral),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireCoral),
                            modifier = Modifier.minimumInteractiveComponentSize().testTag("reject_btn_${item.id}")
                        ) {
                            Text("Reject")
                        }
                    }
                } else if (!item.reviewerNote.isNullOrBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text("Reviewer Note: ${item.reviewerNote}", style = MaterialTheme.typography.bodySmall, color = EmpireEmerald)
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    state: EmpireUiState,
    onToggleSetting: (SettingEntity) -> Unit,
    onToggleSessionLock: () -> Unit,
    onResetDemoData: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("settings_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireCyan.copy(alpha = 0.4f)) {
                Text("Security & Session Governance", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                Text("Active Session ID: ${state.securityPosture.activeSessionId}", style = MaterialTheme.typography.labelMedium, color = EmpireGold)
                Text("Secrets Handling: Environment-scoped only (zero hardcoded credentials).", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Text("Etsy API Credentials: Not exposed or stored in client UI.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onToggleSessionLock,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (state.securityPosture.sessionAuthenticated) EmpirePurple else EmpireEmerald
                        ),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text(if (state.securityPosture.sessionAuthenticated) "Lock Governance Session" else "Unlock Governance Session")
                    }
                    OutlinedButton(
                        onClick = onResetDemoData,
                        border = BorderStroke(1.dp, EmpireGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireGold),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Reset Demo SQLite")
                    }
                }
            }
        }

        items(state.settings, key = { it.settingKey }) { setting ->
            val isBoolean = setting.settingValue == "true" || setting.settingValue == "false"
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(setting.settingKey, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            StatusBadge(setting.category, NavyElevated, EmpirePurpleBright)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(setting.description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    if (isBoolean) {
                        Switch(
                            checked = setting.settingValue == "true",
                            onCheckedChange = { onToggleSetting(setting) }
                        )
                    } else {
                        StatusBadge(setting.settingValue, EmpireAmberTint, EmpireAmber)
                    }
                }
            }
        }
    }
}
