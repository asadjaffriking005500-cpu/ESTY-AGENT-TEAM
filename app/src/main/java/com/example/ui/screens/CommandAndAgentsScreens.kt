package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.agents.AgentRegistry
import com.example.agents.AiEmployeeAgent
import com.example.ui.components.*
import com.example.ui.navigation.SidebarSection
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState

@Composable
fun CeoCommandCenterScreen(
    state: EmpireUiState,
    onNavigate: (SidebarSection) -> Unit,
    onRunCeoDryRun: (String, String) -> Unit,
    onGenerateReport: () -> Unit,
    modifier: Modifier = Modifier
) {
    var objective by remember { mutableStateOf("Expand Q1 digital ledger & planner catalog") }
    var targetMargin by remember { mutableStateOf("82") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("ceo_command_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard(borderColor = EmpireGold.copy(alpha = 0.4f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_ai_architect_crest_1796377227134),
                        contentDescription = "AI Architect Crest",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        StatusBadge("CEO ORCHESTRATOR • PROVIDER DISCONNECTED", EmpireAmberTint, EmpireAmber)
                        Spacer(Modifier.height(6.dp))
                        Text("CEO Command Center", style = MaterialTheme.typography.headlineSmall, color = TextPrimary)
                        Text(
                            "Coordinate strategic directives across all 9 modular AI agents. Live AI inference stays disabled until a provider is connected.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        // System Connection Matrix
        item {
            EmpireCard {
                Text("Architecture & Integration Readiness", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(10.dp))
                ReadinessRow("Room SQLite Database", "14 Structured Models Operational", true)
                ReadinessRow("Modular AI Agent Contracts", "9 Services • Strict I/O Schemas Validated", true)
                ReadinessRow("Human Approval Governance Gate", "Publish / Delete / Pricing Protected", state.securityPosture.approvalGateEnforced)
                ReadinessRow("Etsy Open API v3 OAuth2", "Not Connected (Zero Fake Connections)", state.securityPosture.etsyOAuthConfigured)
                ReadinessRow("External AI LLM Provider", "Not Connected (Zero Fake AI Responses)", state.securityPosture.aiProviderConfigured)
            }
        }

        // Executive Directive Schema Tester
        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Text("Executive Directive Pipeline (Dry-Run)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text(
                    "Validates CEO Agent input schema locally and records the audit entry in SQLite.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = objective,
                    onValueChange = { objective = it },
                    label = { Text("Strategic Objective") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = targetMargin,
                    onValueChange = { targetMargin = it },
                    label = { Text("Target Net Margin % (20-98)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onRunCeoDryRun(objective, targetMargin) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Validate Directive Schema")
                    }
                    OutlinedButton(
                        onClick = onGenerateReport,
                        border = BorderStroke(1.dp, EmpireGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireGold),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Snapshot Report")
                    }
                }
            }
        }

        item {
            EmpireCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Pending Governance Queue", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                    TextButton(onClick = { onNavigate(SidebarSection.APPROVAL_CENTER) }) {
                        Text("Open Approval Center", color = EmpireGold)
                    }
                }
                Text(
                    "${state.pendingApprovalsCount} actions awaiting explicit operator approval before shop mutation.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun ReadinessRow(label: String, status: String, ready: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            Text(status, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        StatusBadge(
            text = if (ready) "READY" else "DISCONNECTED",
            containerColor = if (ready) EmpireEmeraldTint else EmpireAmberTint,
            contentColor = if (ready) EmpireEmerald else EmpireAmber
        )
    }
}

@Composable
fun AiEmployeesScreen(
    state: EmpireUiState,
    onRunAgentAction: (agentId: String, payload: Map<String, String>, attemptProviderCall: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var expandedAgentId by remember { mutableStateOf<String?>(AgentRegistry.allServices.first().agentId) }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("ai_employees_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireAmber.copy(alpha = 0.45f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Filled.Info, contentDescription = null, tint = EmpireAmber)
                    Column {
                        Text("AI Provider Not Connected (Honest Architecture)", style = MaterialTheme.typography.titleMedium, color = EmpireAmber)
                        Text(
                            "All 9 modular AI employees expose real Kotlin contracts, input/output JSON schemas, validation, error handling, and SQLite task history—without simulating fake AI responses.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        items(AgentRegistry.allServices, key = { it.agentId }) { service ->
            val entity = state.agents.firstOrNull { it.agentId == service.agentId }
            val recentTasks = state.agentTasks.filter { it.agentId == service.agentId }.take(3)
            val isExpanded = expandedAgentId == service.agentId

            AgentModuleCard(
                service = service,
                taskStatus = entity?.taskStatus ?: "STANDBY",
                lastSummary = entity?.lastActivitySummary ?: "Ready",
                recentTasks = recentTasks,
                expanded = isExpanded,
                onToggleExpand = {
                    expandedAgentId = if (isExpanded) null else service.agentId
                },
                onValidateSchema = { payload -> onRunAgentAction(service.agentId, payload, false) },
                onAttemptProviderCall = { payload -> onRunAgentAction(service.agentId, payload, true) }
            )
        }
    }
}

@Composable
private fun AgentModuleCard(
    service: AiEmployeeAgent,
    taskStatus: String,
    lastSummary: String,
    recentTasks: List<com.example.data.local.AgentTaskEntity>,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onValidateSchema: (Map<String, String>) -> Unit,
    onAttemptProviderCall: (Map<String, String>) -> Unit
) {
    EmpireCard(
        borderColor = if (expanded) EmpirePurple else NavyCardBorder,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToggleExpand() }
                .minimumInteractiveComponentSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(service.displayName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    StatusBadge(service.providerState.label, EmpireAmberTint, EmpireAmber)
                }
                Text(service.roleTitle, style = MaterialTheme.typography.bodySmall, color = EmpirePurpleBright)
                Spacer(Modifier.height(4.dp))
                Text(service.responsibility, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            Icon(
                imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = "Toggle agent details",
                tint = TextSecondary
            )
        }

        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusBadge("TASK: $taskStatus", EmpirePurpleGlow, EmpirePurpleBright)
            if (service.requiresHumanApproval) {
                StatusBadge("APPROVAL REQUIRED", EmpireGoldTint, EmpireGold)
            } else {
                StatusBadge("READ-ONLY SAFE", EmpireEmeraldTint, EmpireEmerald)
            }
        }

        AnimatedVisibility(visible = expanded) {
            Column(modifier = Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                HorizontalDivider(color = NavyCardBorder)
                Text("Approval Policy: ${service.approvalPolicy}", style = MaterialTheme.typography.bodySmall, color = EmpireGold)
                Text("Last Activity: $lastSummary", style = MaterialTheme.typography.bodySmall, color = TextSecondary)

                SchemaBlock("Input Schema", service.inputSchemaJson)
                SchemaBlock("Output Schema", service.outputSchemaJson)

                val defaultPayload = remember(service.agentId) { samplePayloadMap(service.agentId) }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onValidateSchema(defaultPayload) },
                        colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Run Schema Dry-Run")
                    }
                    OutlinedButton(
                        onClick = { onAttemptProviderCall(defaultPayload) },
                        border = BorderStroke(1.dp, EmpireAmber),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireAmber),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Test Provider Call")
                    }
                }

                if (recentTasks.isNotEmpty()) {
                    Text("Activity History (${recentTasks.size})", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    recentTasks.forEach { task ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = NavyElevated,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("${task.taskTitle} • ${task.status}", style = MaterialTheme.typography.labelMedium, color = TextPrimary)
                                Text(
                                    task.errorMessage ?: task.outputPayloadJson ?: task.inputPayloadJson,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextMuted
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SchemaBlock(title: String, json: String) {
    Column {
        Text(title, style = MaterialTheme.typography.labelMedium, color = EmpireCyan)
        Spacer(Modifier.height(4.dp))
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = NavyVoid,
            border = BorderStroke(1.dp, NavyCardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = json,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

private fun samplePayloadMap(agentId: String): Map<String, String> = when (agentId) {
    "ceo_agent" -> mapOf("objective" to "Scale digital bookkeeping bundles", "targetMarginPct" to "84")
    "research_agent" -> mapOf("nicheSeed" to "adhd digital planner", "maxCompetition" to "50")
    "product_agent" -> mapOf("ideaTitle" to "Freelancer Tax Hub", "category" to "PRINTABLE", "targetPriceUsd" to "29.00")
    "ebook_agent" -> mapOf("topic" to "Etsy Traffic Playbook", "targetAudience" to "Digital Creators", "chapterCount" to "8")
    "design_agent" -> mapOf("productSku" to "EE-PLN-001", "aspectRatio" to "4:3")
    "seo_agent" -> mapOf("listingTitle" to "2027 ADHD Digital Planner GoodNotes iPad", "tagsCount" to "13")
    "sales_agent" -> mapOf("windowDays" to "14")
    "marketing_agent" -> mapOf("campaignName" to "Q1 Bundle Launch", "dailyBudgetUsd" to "10.00")
    else -> mapOf("action" to "SYNC_READ_ONLY", "targetId" to "DEMO-SHOP")
}
