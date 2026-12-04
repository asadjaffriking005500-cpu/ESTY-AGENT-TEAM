package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.*
import com.example.ui.navigation.SidebarSection
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState

@Composable
fun DashboardScreen(
    state: EmpireUiState,
    onNavigate: (SidebarSection) -> Unit,
    onSelectSalesWindow: (Int) -> Unit,
    onQueueRecommendationApproval: (String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleSales = if (state.salesWindowDays == 7) state.sales.takeLast(7) else state.sales
    val windowRevenue = visibleSales.sumOf { it.grossRevenueUsd }
    val windowProfit = visibleSales.sumOf { it.netProfitUsd }
    val windowOrders = visibleSales.sumOf { it.ordersCount }
    val marginPct = roundPct(windowProfit, windowRevenue)
    val avgSeo = if (state.listings.isEmpty()) 0 else state.listings.sumOf { it.seoScore } / state.listings.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("dashboard_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            DemoModeBanner(visible = state.showDemoBanners)
        }

        // Hero Executive Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large)
                    .background(NavySurface)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_empire_hero_banner_1796377225543),
                    contentDescription = "Etsy Empire AI futuristic command banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    NavyVoid.copy(alpha = 0.92f),
                                    NavyDeep.copy(alpha = 0.78f),
                                    NavyVoid.copy(alpha = 0.88f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusBadge(
                            text = "MILESTONE 1 • FOUNDATION READY",
                            containerColor = EmpirePurpleGlow,
                            contentColor = EmpirePurpleBright
                        )
                        StatusBadge(
                            text = "${state.pendingApprovalsCount} PENDING APPROVALS",
                            containerColor = EmpireGoldTint,
                            contentColor = EmpireGold,
                            modifier = Modifier.clickable { onNavigate(SidebarSection.APPROVAL_CENTER) }
                        )
                    }
                    Text(
                        text = "Etsy Empire Executive Cockpit",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "Unified Room SQLite commerce core, 9 modular AI employee schemas, and strict human-in-the-loop approval gates.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Button(
                            onClick = { onNavigate(SidebarSection.CEO_COMMAND_CENTER) },
                            colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("btn_open_ceo_center")
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("CEO Command")
                        }
                        OutlinedButton(
                            onClick = { onNavigate(SidebarSection.AI_EMPLOYEES) },
                            border = BorderStroke(1.dp, EmpireGold.copy(alpha = 0.6f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireGold),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("btn_open_ai_employees")
                        ) {
                            Icon(Icons.Filled.SmartToy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("9 AI Agents")
                        }
                    }
                }
            }
        }

        // KPI Grid (Revenue, Orders, Products, Estimated Profit)
        item {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val twoCol = maxWidth >= 560.dp
                val fourCol = maxWidth >= 960.dp
                val kpis = listOf(
                    KpiSpec("Revenue Overview (${state.salesWindowDays}D)", formatUsd(windowRevenue), "Demo gross sales", "DEMO", Icons.Filled.AttachMoney, EmpirePurpleBright),
                    KpiSpec("Total Orders (${state.salesWindowDays}D)", "$windowOrders", "${state.orders.size} recent queue items", "DEMO", Icons.Filled.ShoppingBag, EmpireCyan),
                    KpiSpec("Total Products", "${state.products.size}", "${state.listings.size} listing drafts/active", "SQLITE", Icons.Filled.Inventory2, EmpireGold),
                    KpiSpec("Estimated Profit", formatUsd(windowProfit), "$marginPct% net margin after fees", "DEMO", Icons.AutoMirrored.Filled.TrendingUp, EmpireEmerald)
                )
                if (fourCol) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        kpis.forEach { k ->
                            KpiMetricCard(k.title, k.value, k.sub, k.badge, k.icon, k.color, Modifier.weight(1f))
                        }
                    }
                } else if (twoCol) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            KpiMetricCard(kpis[0].title, kpis[0].value, kpis[0].sub, kpis[0].badge, kpis[0].icon, kpis[0].color, Modifier.weight(1f))
                            KpiMetricCard(kpis[1].title, kpis[1].value, kpis[1].sub, kpis[1].badge, kpis[1].icon, kpis[1].color, Modifier.weight(1f))
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            KpiMetricCard(kpis[2].title, kpis[2].value, kpis[2].sub, kpis[2].badge, kpis[2].icon, kpis[2].color, Modifier.weight(1f))
                            KpiMetricCard(kpis[3].title, kpis[3].value, kpis[3].sub, kpis[3].badge, kpis[3].icon, kpis[3].color, Modifier.weight(1f))
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            KpiMetricCard(kpis[0].title, kpis[0].value, kpis[0].sub, kpis[0].badge, kpis[0].icon, kpis[0].color, Modifier.weight(1f))
                            KpiMetricCard(kpis[1].title, kpis[1].value, kpis[1].sub, kpis[1].badge, kpis[1].icon, kpis[1].color, Modifier.weight(1f))
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            KpiMetricCard(kpis[2].title, kpis[2].value, kpis[2].sub, kpis[2].badge, kpis[2].icon, kpis[2].color, Modifier.weight(1f))
                            KpiMetricCard(kpis[3].title, kpis[3].value, kpis[3].sub, kpis[3].badge, kpis[3].icon, kpis[3].color, Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Sales Chart + Business Health Overview
        item {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val wide = maxWidth >= 840.dp
                if (wide) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        SalesChartCard(visibleSales, state.salesWindowDays, onSelectSalesWindow, Modifier.weight(1.45f))
                        BusinessHealthCard(avgSeo, marginPct, state, Modifier.weight(1f))
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        SalesChartCard(visibleSales, state.salesWindowDays, onSelectSalesWindow)
                        BusinessHealthCard(avgSeo, marginPct, state)
                    }
                }
            }
        }

        // Active AI Agents Overview (Honest Disconnected Provider Status)
        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.4f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Active AI Agents", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                        Text(
                            "0 / ${state.agents.size} Live AI Providers • ${state.agents.size} Modular Schemas on Standby",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    TextButton(onClick = { onNavigate(SidebarSection.AI_EMPLOYEES) }) {
                        Text("Inspect Roster", color = EmpireGold)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    state.agents.take(5).forEach { agent ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = NavyElevated,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onNavigate(SidebarSection.AI_EMPLOYEES) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(agent.displayName, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                    Text(agent.roleTitle, style = MaterialTheme.typography.bodySmall, color = TextMuted)
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    StatusBadge(
                                        text = agent.taskStatus,
                                        containerColor = EmpirePurpleGlow,
                                        contentColor = EmpirePurpleBright
                                    )
                                    StatusBadge(
                                        text = "AI OFF",
                                        containerColor = EmpireAmberTint,
                                        contentColor = EmpireAmber
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // AI Recommendations + Recent Activities
        item {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val wide = maxWidth >= 840.dp
                if (wide) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        RecommendationsCard(onQueueRecommendationApproval, onNavigate, Modifier.weight(1f))
                        RecentActivitiesCard(state, Modifier.weight(1f))
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        RecommendationsCard(onQueueRecommendationApproval, onNavigate)
                        RecentActivitiesCard(state)
                    }
                }
            }
        }
    }
}

@Composable
private fun SalesChartCard(
    sales: List<com.example.data.local.SaleEntity>,
    windowDays: Int,
    onSelectSalesWindow: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    EmpireCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Sales & Profit Trajectory", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Clearly labeled demo revenue vs net profit", style = MaterialTheme.typography.bodySmall, color = TextMuted)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(7, 14).forEach { days ->
                    FilterChip(
                        selected = windowDays == days,
                        onClick = { onSelectSalesWindow(days) },
                        label = { Text("${days}D") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = EmpirePurple,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        RevenueAreaChart(sales = sales)
    }
}

@Composable
private fun BusinessHealthCard(
    avgSeo: Int,
    marginPct: Int,
    state: EmpireUiState,
    modifier: Modifier = Modifier
) {
    EmpireCard(modifier = modifier) {
        Text("Business Health Overview", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
        Text("Operational & governance posture", style = MaterialTheme.typography.bodySmall, color = TextMuted)
        Spacer(Modifier.height(14.dp))
        HealthGaugeBar(
            label = "Listing SEO Readiness",
            scorePct = avgSeo,
            detail = "Average score across ${state.listings.size} SQLite listings (Demo)",
            barColor = EmpirePurpleBright
        )
        Spacer(Modifier.height(12.dp))
        HealthGaugeBar(
            label = "Net Profit Margin",
            scorePct = marginPct,
            detail = "Estimated margin after Etsy 6.5% + payment fees (Demo)",
            barColor = EmpireGold
        )
        Spacer(Modifier.height(12.dp))
        HealthGaugeBar(
            label = "Fulfillment SLA",
            scorePct = 96,
            detail = "${state.orders.count { it.fulfillmentStatus != "NEW" }}/${state.orders.size} orders fulfilled on time (Demo)",
            barColor = EmpireEmerald
        )
        Spacer(Modifier.height(12.dp))
        HealthGaugeBar(
            label = "Security & Approval Gate",
            scorePct = if (state.securityPosture.approvalGateEnforced) 100 else 50,
            detail = "Zero secrets exposed • Human approval required for writes",
            barColor = EmpireCyan
        )
    }
}

@Composable
private fun RecommendationsCard(
    onQueueApproval: (String, String, String) -> Unit,
    onNavigate: (SidebarSection) -> Unit,
    modifier: Modifier = Modifier
) {
    EmpireCard(modifier = modifier, borderColor = EmpireGold.copy(alpha = 0.35f)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("AI Recommendations", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Rule-based demo heuristics (AI provider disconnected)", style = MaterialTheme.typography.bodySmall, color = EmpireGold)
            }
            StatusBadge("DEMO RULES", EmpireGoldTint, EmpireGold)
        }
        Spacer(Modifier.height(12.dp))
        val recs = listOf(
            Triple(
                "Publish High-Score Bookkeeping Ledger",
                "SEO Score 91/100 with low competition (38). Queue draft for Approval Center.",
                "seo_agent"
            ),
            Triple(
                "Launch 15% Planner + eBook Bundle",
                "Pairs top AOV SKUs to lift average order value by an estimated +\$4.80 (Demo).",
                "marketing_agent"
            )
        )
        recs.forEach { (title, desc, agent) ->
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = NavyElevated,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { onQueueApproval(agent, title, desc) },
                            border = BorderStroke(1.dp, EmpirePurple),
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Text("Send to Approval")
                        }
                        TextButton(onClick = { onNavigate(SidebarSection.APPROVAL_CENTER) }) {
                            Text("View Queue", color = EmpireGold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RecentActivitiesCard(
    state: EmpireUiState,
    modifier: Modifier = Modifier
) {
    EmpireCard(modifier = modifier) {
        Text("Recent Activities", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
        Text("Audited SQLite agent tasks & approval actions", style = MaterialTheme.typography.bodySmall, color = TextMuted)
        Spacer(Modifier.height(12.dp))
        if (state.agentTasks.isEmpty()) {
            Text("No agent tasks recorded yet.", color = TextMuted)
        } else {
            state.agentTasks.take(5).forEach { task ->
                val badgeColor = when (task.status) {
                    "SCHEMA_VALIDATED_DRY_RUN" -> EmpireEmerald
                    "BLOCKED_NO_AI_PROVIDER" -> EmpireAmber
                    else -> EmpireCoral
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 7.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                        Text(task.taskTitle, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text(
                            task.errorMessage ?: task.outputPayloadJson ?: task.inputPayloadJson,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            maxLines = 2
                        )
                    }
                    StatusBadge(
                        text = task.agentId,
                        containerColor = badgeColor.copy(alpha = 0.16f),
                        contentColor = badgeColor
                    )
                }
                HorizontalDivider(color = NavyCardBorder.copy(alpha = 0.5f))
            }
        }
    }
}

private data class KpiSpec(
    val title: String,
    val value: String,
    val sub: String,
    val badge: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)
