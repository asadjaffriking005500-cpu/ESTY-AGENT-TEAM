package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.CustomerMessageEntity
import com.example.data.local.ListingEntity
import com.example.data.local.OrderEntity
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState

@Composable
fun SeoManagerScreen(
    state: EmpireUiState,
    onRunSeoSchemaCheck: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var titleDraft by remember { mutableStateOf("2027 ADHD Digital Planner, GoodNotes iPad Planner, Hyperlinked Daily Hub") }
    var tagsDraft by remember { mutableStateOf("adhd planner, goodnotes planner, ipad planner, digital planner, productivity") }
    val tagList = remember(tagsDraft) { tagsDraft.split(",").map { it.trim() }.filter { it.isNotEmpty() } }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("seo_manager_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Text("SEO Manager & Etsy Tag Validator", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Deterministic Etsy rules: max 140 chars title, max 13 tags (each <=20 chars).", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = titleDraft, onValueChange = { titleDraft = it }, label = { Text("Listing Title (${titleDraft.length}/140)") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = tagsDraft, onValueChange = { tagsDraft = it }, label = { Text("Comma-Separated Tags (${tagList.size}/13)") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatusBadge(
                        if (titleDraft.length <= 140) "TITLE OK" else "TOO LONG",
                        if (titleDraft.length <= 140) EmpireEmeraldTint else EmpireCoralTint,
                        if (titleDraft.length <= 140) EmpireEmerald else EmpireCoral
                    )
                    val allTagsValid = tagList.size in 1..13 && tagList.all { it.length <= 20 }
                    StatusBadge(
                        if (allTagsValid) "TAGS VALID (${tagList.size}/13)" else "CHECK TAG LENGTHS",
                        if (allTagsValid) EmpireEmeraldTint else EmpireAmberTint,
                        if (allTagsValid) EmpireEmerald else EmpireAmber
                    )
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = { onRunSeoSchemaCheck(titleDraft, tagList.size.toString()) },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Run SEO Agent Schema Check")
                }
            }
        }

        items(state.keywords.take(5), key = { it.id }) { kw ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(kw.phrase, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                    StatusBadge("${kw.monthlySearchVolume}/mo", EmpirePurpleGlow, EmpirePurpleBright)
                }
            }
        }
    }
}

@Composable
fun ListingManagerScreen(
    state: EmpireUiState,
    onRequestPublishListing: (ListingEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("listing_manager_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        items(state.listings, key = { it.id }) { listing ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    StatusBadge(listing.etsyListingId, NavyElevated, EmpireCyan)
                    StatusBadge(listing.state, EmpireGoldTint, EmpireGold)
                }
                Spacer(Modifier.height(8.dp))
                Text(listing.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(Modifier.height(4.dp))
                Text("Tags: ${listing.tagsCsv}", style = MaterialTheme.typography.bodySmall, color = TextMuted)
                Spacer(Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("${formatUsd(listing.priceUsd)} • SEO ${listing.seoScore}/100 • ${listing.viewsCount} views", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    OutlinedButton(
                        onClick = { onRequestPublishListing(listing) },
                        border = BorderStroke(1.dp, EmpireGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = EmpireGold),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Request Publish")
                    }
                }
            }
        }
    }
}

@Composable
fun EtsyStoreScreen(
    state: EmpireUiState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("etsy_store_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireAmber.copy(alpha = 0.5f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Icon(Icons.Filled.Storefront, contentDescription = null, tint = EmpireAmber)
                    Column {
                        Text("Etsy Store Connection: NOT CONNECTED", style = MaterialTheme.typography.titleLarge, color = EmpireAmber)
                        Text(
                            "No fake Etsy connections are simulated. Real shop sync requires Etsy Open API v3 OAuth2 PKCE credentials configured securely server-side.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        item {
            EmpireCard {
                Text("OAuth2 Security & Scope Architecture", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(10.dp))
                ScopeItem("listings_r / shops_r", "Read-only catalog & shop health synchronization", "PLANNED")
                ScopeItem("transactions_r", "Order & receipt ingestion into Room SQLite", "PLANNED")
                ScopeItem("listings_w", "Strictly gated behind Approval Center human review", "GATED")
                ScopeItem("Web Scraping", "Permanently prohibited by platform architecture", "BLOCKED")
            }
        }
    }
}

@Composable
private fun ScopeItem(scope: String, desc: String, badge: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(scope, style = MaterialTheme.typography.labelMedium, color = EmpirePurpleBright)
            Text(desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        StatusBadge(badge, NavyElevated, EmpireGold)
    }
}

@Composable
fun OrdersScreen(
    state: EmpireUiState,
    onCycleOrderStatus: (OrderEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var filter by remember { mutableStateOf("ALL") }
    val filtered = remember(state.orders, filter) {
        if (filter == "ALL") state.orders else state.orders.filter { it.fulfillmentStatus == filter }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("orders_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("ALL", "NEW", "DIGITAL_DELIVERED", "COMPLETED").forEach { st ->
                    FilterChip(selected = filter == st, onClick = { filter = st }, label = { Text(st.replace("_", " ")) })
                }
            }
        }

        items(filtered, key = { it.id }) { order ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("${order.orderNumber} • ${order.buyerAlias}", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    StatusBadge(order.fulfillmentStatus, EmpireEmeraldTint, EmpireEmerald)
                }
                Spacer(Modifier.height(4.dp))
                Text("${order.productTitle} (x${order.quantity})", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Total ${formatUsd(order.totalUsd)} • Est. Fees ${formatUsd(order.etsyFeesUsd)}", style = MaterialTheme.typography.labelMedium, color = EmpireGold)
                    TextButton(onClick = { onCycleOrderStatus(order) }) {
                        Text("Advance Status", color = EmpirePurpleBright)
                    }
                }
            }
        }
    }
}

@Composable
fun CustomerMessagesScreen(
    state: EmpireUiState,
    onQueueBuyerReply: (CustomerMessageEntity, String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("customer_messages_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        items(state.customerMessages, key = { it.id }) { msg ->
            var draftText by remember(msg.id, msg.draftReply) { mutableStateOf(msg.draftReply.orEmpty()) }
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${msg.buyerAlias} • ${msg.orderNumber}", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    StatusBadge(msg.status, EmpirePurpleGlow, EmpirePurpleBright)
                }
                Spacer(Modifier.height(4.dp))
                Text(msg.subject, style = MaterialTheme.typography.titleSmall, color = EmpireGold)
                Spacer(Modifier.height(6.dp))
                Text(msg.messageBody, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = draftText,
                    onValueChange = { draftText = it },
                    label = { Text("Reply Draft (Requires Approval Before Sending)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = { onQueueBuyerReply(msg, draftText) },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Queue Reply for Approval")
                }
            }
        }
    }
}

@Composable
fun SalesAnalyticsScreen(
    state: EmpireUiState,
    modifier: Modifier = Modifier
) {
    val totalRev = state.totalDemoRevenue
    val totalProfit = state.totalDemoProfit
    val avgConversion = if (state.sales.isEmpty()) 0.0 else state.sales.sumOf { it.conversionRatePct } / state.sales.size

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("sales_analytics_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard {
                Text("14-Day Revenue & Profit Analytics (Demo)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(10.dp))
                RevenueAreaChart(sales = state.sales)
            }
        }

        item {
            EmpireCard {
                Text("Channel Contribution (Demo)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(10.dp))
                val grouped = state.sales.groupBy { it.channel }
                val maxChan = grouped.values.maxOfOrNull { list -> list.sumOf { it.grossRevenueUsd } } ?: 1.0
                grouped.forEach { (channel, list) ->
                    val sum = list.sumOf { it.grossRevenueUsd }
                    val pct = ((sum / maxChan) * 100).toInt().coerceIn(5, 100)
                    HealthGaugeBar(channel.replace("_", " "), pct, "Gross ${formatUsd(sum)} • ${list.sumOf { it.ordersCount }} orders", EmpireGold)
                    Spacer(Modifier.height(10.dp))
                }
                Text("Avg Conversion Rate: ${"%.2f".format(avgConversion)}% | Net Profit: ${formatUsd(totalProfit)} / ${formatUsd(totalRev)}", style = MaterialTheme.typography.labelMedium, color = EmpireEmerald)
            }
        }
    }
}

@Composable
fun ProfitCalculatorScreen(
    state: EmpireUiState,
    onAddExpense: (String, String, Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var salePriceInput by remember { mutableStateOf("24.00") }
    var cogsInput by remember { mutableStateOf("1.20") }
    var includeOffsiteAds by remember { mutableStateOf(false) }

    val salePrice = salePriceInput.toDoubleOrNull() ?: 0.0
    val cogs = cogsInput.toDoubleOrNull() ?: 0.0
    val listingFee = 0.20
    val transactionFee = salePrice * 0.065
    val paymentFee = salePrice * 0.03 + 0.25
    val offsiteFee = if (includeOffsiteAds) salePrice * 0.15 else 0.0
    val totalFees = listingFee + transactionFee + paymentFee + offsiteFee
    val netProfit = salePrice - cogs - totalFees
    val margin = if (salePrice > 0) (netProfit / salePrice) * 100.0 else 0.0

    var expTitle by remember { mutableStateOf("") }
    var expAmount by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("profit_calculator_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireGold.copy(alpha = 0.45f)) {
                Text("Etsy Profit & Fee Calculator", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Exact deterministic Etsy fee model: \$0.20 listing + 6.5% transaction + 3%+\$0.25 processing.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = salePriceInput, onValueChange = { salePriceInput = it }, label = { Text("Sale Price \$") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = cogsInput, onValueChange = { cogsInput = it }, label = { Text("COGS / Delivery \$") }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Include 15% Offsite Ads Fee", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    Switch(checked = includeOffsiteAds, onCheckedChange = { includeOffsiteAds = it })
                }
                Spacer(Modifier.height(10.dp))
                Surface(shape = MaterialTheme.shapes.small, color = NavyElevated, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Estimated Etsy Fees: ${formatUsd(totalFees)}", style = MaterialTheme.typography.bodySmall, color = EmpireAmber)
                        Text("Estimated Net Profit: ${formatUsd(netProfit)} (${"%.1f".format(margin)}% margin)", style = MaterialTheme.typography.titleMedium, color = if (netProfit >= 0) EmpireEmerald else EmpireCoral)
                    }
                }
            }
        }

        item {
            EmpireCard {
                Text("Expense Ledger (SQLite)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = expTitle, onValueChange = { expTitle = it }, label = { Text("Expense Title") }, modifier = Modifier.weight(1.4f))
                    OutlinedTextField(value = expAmount, onValueChange = { expAmount = it }, label = { Text("USD") }, modifier = Modifier.weight(0.6f))
                }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        val amt = expAmount.toDoubleOrNull()
                        if (expTitle.isNotBlank() && amt != null && amt > 0) {
                            onAddExpense(expTitle.trim(), "SOFTWARE", amt)
                            expTitle = ""
                            expAmount = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Record Expense")
                }
            }
        }

        items(state.expenses, key = { it.id }) { exp ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(exp.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text("${exp.category} • ${exp.billingCycle}", style = MaterialTheme.typography.bodySmall, color = TextMuted)
                    }
                    Text(formatUsd(exp.amountUsd), style = MaterialTheme.typography.titleMedium, color = EmpireCoral)
                }
            }
        }
    }
}

@Composable
fun MarketingCenterScreen(
    state: EmpireUiState,
    onQueueCampaignApproval: (String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var campaignName by remember { mutableStateOf("Q1 Digital Planner Bundle 15% Off") }
    var budgetCap by remember { mutableStateOf("10.00") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("marketing_center_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Text("Marketing & Growth Center", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("All paid ad budgets & coupon promotions are gated behind Approval Center.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = campaignName, onValueChange = { campaignName = it }, label = { Text("Campaign Title") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = budgetCap, onValueChange = { budgetCap = it }, label = { Text("Daily Cap USD") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {
                        onQueueCampaignApproval(
                            "marketing_agent",
                            "Launch Campaign: $campaignName",
                            "Daily Cap: \$$budgetCap | Etsy Ads API: Disconnected (Dry-Run)"
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Submit Campaign to Approval Center")
                }
            }
        }
    }
}
