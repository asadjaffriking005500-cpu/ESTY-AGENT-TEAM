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
import com.example.data.local.ProductEntity
import com.example.data.local.ProductIdeaEntity
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState

@Composable
fun MarketResearchScreen(
    state: EmpireUiState,
    onAddKeyword: (String, String, Int, Int, Double) -> Unit,
    modifier: Modifier = Modifier
) {
    var phrase by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Planners") }
    var volume by remember { mutableStateOf("12000") }
    var competition by remember { mutableStateOf("35") }
    var avgPrice by remember { mutableStateOf("24.00") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("market_research_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.4f)) {
                Text("Market Research & Niche Demand", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text(
                    "Log and rank Etsy keyword niches in SQLite. Web scraping is strictly disabled; live market telemetry awaits Etsy Open API v3.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = phrase, onValueChange = { phrase = it }, label = { Text("Keyword Phrase") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = volume, onValueChange = { volume = it }, label = { Text("Monthly Vol") }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = competition, onValueChange = { competition = it }, label = { Text("Comp (0-100)") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = avgPrice, onValueChange = { avgPrice = it }, label = { Text("Avg Price \$") }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {
                        if (phrase.isNotBlank()) {
                            onAddKeyword(
                                phrase.trim(),
                                category.trim().ifBlank { "General" },
                                volume.toIntOrNull() ?: 5000,
                                competition.toIntOrNull() ?: 50,
                                avgPrice.toDoubleOrNull() ?: 19.0
                            )
                            phrase = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Save Keyword to SQLite")
                }
            }
        }

        items(state.keywords, key = { it.id }) { kw ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(kw.phrase, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("${kw.category} • Avg ${formatUsd(kw.avgPriceUsd)} • ${kw.trendDirection}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    StatusBadge("OPP ${kw.opportunityScore}/100", EmpireGoldTint, EmpireGold)
                }
                Spacer(Modifier.height(10.dp))
                HealthGaugeBar("Opportunity vs Competition (${kw.competitionScore}/100)", kw.opportunityScore, "Est. ${kw.monthlySearchVolume} searches/mo${if (kw.isDemoData) " (Demo)" else ""}", EmpirePurpleBright)
            }
        }
    }
}

@Composable
fun CompetitorResearchScreen(
    state: EmpireUiState,
    onAddCompetitor: (String, String, Int, Double, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var shopName by remember { mutableStateOf("") }
    var niche by remember { mutableStateOf("Digital Planners") }
    var monthlySales by remember { mutableStateOf("650") }
    var avgPrice by remember { mutableStateOf("22.00") }
    var listings by remember { mutableStateOf("55") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("competitor_research_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard(borderColor = EmpireCyan.copy(alpha = 0.35f)) {
                Text("Competitor Benchmarks (Zero Scraping)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("Track shop positioning, AOV, and catalog depth cleanly without automated scraping.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = shopName, onValueChange = { shopName = it }, label = { Text("Competitor Shop Name") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = niche, onValueChange = { niche = it }, label = { Text("Niche") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = monthlySales, onValueChange = { monthlySales = it }, label = { Text("Est. Sales/Mo") }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = avgPrice, onValueChange = { avgPrice = it }, label = { Text("Avg Price \$") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = listings, onValueChange = { listings = it }, label = { Text("Listings") }, modifier = Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {
                        if (shopName.isNotBlank()) {
                            onAddCompetitor(
                                shopName.trim(),
                                niche.trim(),
                                monthlySales.toIntOrNull() ?: 300,
                                avgPrice.toDoubleOrNull() ?: 20.0,
                                listings.toIntOrNull() ?: 25
                            )
                            shopName = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Log Competitor")
                }
            }
        }

        items(state.competitors, key = { it.id }) { comp ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(comp.shopName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("${comp.primaryNiche} • ${comp.activeListings} listings • ★ ${comp.rating}", style = MaterialTheme.typography.bodySmall, color = EmpirePurpleBright)
                    }
                    StatusBadge("${comp.estimatedMonthlySales}/mo", EmpireCyanTint, EmpireCyan)
                }
                Spacer(Modifier.height(6.dp))
                Text("Avg Price: ${formatUsd(comp.avgPriceUsd)} — ${comp.strengthNote}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
        }
    }
}

@Composable
fun ProductIdeasScreen(
    state: EmpireUiState,
    onAddIdea: (String, String, Int, String, Int, String) -> Unit,
    onPromoteIdea: (ProductIdeaEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var niche by remember { mutableStateOf("Digital Templates") }
    var demand by remember { mutableStateOf("85") }
    var notes by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("product_ideas_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard {
                Text("Product Idea Backlog", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Idea Title") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = niche, onValueChange = { niche = it }, label = { Text("Niche") }, modifier = Modifier.weight(1.2f))
                    OutlinedTextField(value = demand, onValueChange = { demand = it }, label = { Text("Demand 1-100") }, modifier = Modifier.weight(0.8f))
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Validation Notes") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {
                        if (title.isNotBlank()) {
                            onAddIdea(title.trim(), niche.trim(), demand.toIntOrNull() ?: 80, "LOW", 88, notes.trim().ifBlank { "Added from Idea Lab" })
                            title = ""
                            notes = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Add Idea")
                }
            }
        }

        items(state.productIdeas, key = { it.id }) { idea ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(idea.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("${idea.niche} • Competition: ${idea.competitionLevel} • Est. Margin ${idea.estimatedMarginPct}%", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    StatusBadge(idea.status, EmpireGoldTint, EmpireGold)
                }
                Spacer(Modifier.height(6.dp))
                Text(idea.notes, style = MaterialTheme.typography.bodySmall, color = TextMuted)
                if (idea.status != "PROMOTED") {
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = { onPromoteIdea(idea) },
                        border = BorderStroke(1.dp, EmpirePurple),
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Text("Promote to Product Factory")
                    }
                }
            }
        }
    }
}

@Composable
fun ProductFactoryScreen(
    state: EmpireUiState,
    onAddProduct: (String, String, String, Double, Double, String) -> Unit,
    onRequestDeleteProduct: (ProductEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var sku by remember { mutableStateOf("EE-NEW-007") }
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("DIGITAL_PLANNER") }
    var price by remember { mutableStateOf("24.00") }
    var spec by remember { mutableStateOf("Hyperlinked PDF + Template Pack") }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("product_factory_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { DemoModeBanner(state.showDemoBanners) }

        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Text("Product Factory (SQLite Catalog)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = sku, onValueChange = { sku = it }, label = { Text("SKU") }, modifier = Modifier.weight(0.9f))
                    OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price \$") }, modifier = Modifier.weight(0.8f))
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Product Title") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("DIGITAL_PLANNER", "EBOOK", "DESIGN_PACK").forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat.replace("_", " ")) }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = spec, onValueChange = { spec = it }, label = { Text("Deliverable Format Spec") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = {
                        if (title.isNotBlank()) {
                            onAddProduct(sku.trim(), title.trim(), category, price.toDoubleOrNull() ?: 19.0, 1.0, spec.trim())
                            title = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Create Draft SKU")
                }
            }
        }

        items(state.products, key = { it.id }) { prod ->
            EmpireCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${prod.sku} • ${prod.title}", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("${prod.category} • ${prod.formatSpec}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                    StatusBadge(prod.status, EmpirePurpleGlow, EmpirePurpleBright)
                }
                Spacer(Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Price ${formatUsd(prod.priceUsd)} • COGS ${formatUsd(prod.costUsd)}", style = MaterialTheme.typography.labelMedium, color = EmpireGold)
                    TextButton(onClick = { onRequestDeleteProduct(prod) }) {
                        Text("Request Delete", color = EmpireCoral)
                    }
                }
            }
        }
    }
}

@Composable
fun EbookStudioScreen(
    state: EmpireUiState,
    onRunEbookSchemaCheck: (String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var topic by remember { mutableStateOf("Faceless Pinterest & Etsy Traffic Playbook") }
    var audience by remember { mutableStateOf("Digital Product Sellers") }
    var chapters by remember { mutableStateOf("8") }
    val ebooks = remember(state.products) { state.products.filter { it.category == "EBOOK" } }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("ebook_studio_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpireGold.copy(alpha = 0.4f)) {
                Text("eBook Studio", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text(
                    "Structure digital manuscripts, chapter counts, and EPUB/PDF bundles. eBook Agent schema validation runs locally; manuscript generation requires a connected AI provider.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("eBook Topic") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = audience, onValueChange = { audience = it }, label = { Text("Target Audience") }, modifier = Modifier.weight(1.3f))
                    OutlinedTextField(value = chapters, onValueChange = { chapters = it }, label = { Text("Chapters") }, modifier = Modifier.weight(0.7f))
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = { onRunEbookSchemaCheck(topic, audience, chapters) },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Validate eBook Agent Schema")
                }
            }
        }

        items(ebooks, key = { it.id }) { book ->
            EmpireCard {
                Text(book.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Text("${book.sku} • ${book.formatSpec}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(6.dp))
                StatusBadge("${formatUsd(book.priceUsd)} • ${book.status}", EmpireGoldTint, EmpireGold)
            }
        }
    }
}

@Composable
fun DesignStudioScreen(
    state: EmpireUiState,
    onRunDesignSchemaCheck: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSku by remember { mutableStateOf(state.products.firstOrNull()?.sku ?: "EE-PLN-001") }
    var aspectRatio by remember { mutableStateOf("4:3") }
    val designPacks = remember(state.products) { state.products.filter { it.category == "DESIGN_PACK" || it.category == "DIGITAL_PLANNER" } }

    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("design_studio_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            EmpireCard(borderColor = EmpirePurple.copy(alpha = 0.45f)) {
                Text("Design Studio & Mockup Pipeline", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text(
                    "Standardize Etsy listing thumbnail specs (3000x2250 px 4:3, 10-slide gallery checklist) and run Design Agent schema checks.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(value = selectedSku, onValueChange = { selectedSku = it }, label = { Text("Target SKU") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("4:3", "1:1", "3:4").forEach { ratio ->
                        FilterChip(selected = aspectRatio == ratio, onClick = { aspectRatio = ratio }, label = { Text("Aspect $ratio") })
                    }
                }
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = { onRunDesignSchemaCheck(selectedSku, aspectRatio) },
                    colors = ButtonDefaults.buttonColors(containerColor = EmpirePurple),
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Text("Validate Design Spec Schema")
                }
            }
        }

        items(designPacks, key = { it.id }) { pack ->
            EmpireCard {
                Text(pack.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Text("Deliverables: ${pack.formatSpec}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(Modifier.height(6.dp))
                StatusBadge("Etsy 4:3 Ready • ${pack.sku}", EmpireCyanTint, EmpireCyan)
            }
        }
    }
}
