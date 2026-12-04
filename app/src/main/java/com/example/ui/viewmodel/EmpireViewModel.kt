package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.agents.AgentExecutionResult
import com.example.agents.AgentRegistry
import com.example.data.local.*
import com.example.data.repository.EmpireRepository
import com.example.security.SecurityPosture
import com.example.security.SessionManager
import com.example.ui.navigation.SidebarSection
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class EmpireUiState(
    val isLoading: Boolean = true,
    val currentSection: SidebarSection = SidebarSection.DASHBOARD,
    val backStack: List<SidebarSection> = emptyList(),
    val salesWindowDays: Int = 14,
    val products: List<ProductEntity> = emptyList(),
    val productIdeas: List<ProductIdeaEntity> = emptyList(),
    val listings: List<ListingEntity> = emptyList(),
    val orders: List<OrderEntity> = emptyList(),
    val sales: List<SaleEntity> = emptyList(),
    val expenses: List<ExpenseEntity> = emptyList(),
    val keywords: List<KeywordEntity> = emptyList(),
    val competitors: List<CompetitorEntity> = emptyList(),
    val agents: List<AgentEntity> = emptyList(),
    val agentTasks: List<AgentTaskEntity> = emptyList(),
    val approvals: List<ApprovalEntity> = emptyList(),
    val reports: List<ReportEntity> = emptyList(),
    val settings: List<SettingEntity> = emptyList(),
    val customerMessages: List<CustomerMessageEntity> = emptyList(),
    val securityPosture: SecurityPosture = SecurityPosture(
        etsyOAuthConfigured = false,
        aiProviderConfigured = false,
        activeSessionId = "SES-INIT",
        sessionAuthenticated = true
    ),
    val bannerMessage: String? = null
) {
    val pendingApprovalsCount: Int
        get() = approvals.count { it.status == "PENDING" }

    val totalDemoRevenue: Double
        get() = sales.sumOf { it.grossRevenueUsd }

    val totalDemoProfit: Double
        get() = sales.sumOf { it.netProfitUsd }

    val totalDemoOrders: Int
        get() = sales.sumOf { it.ordersCount }

    val showDemoBanners: Boolean
        get() = settings.firstOrNull { it.settingKey == "show_demo_banners" }?.settingValue != "false"
}

class EmpireViewModel(application: Application) : AndroidViewModel(application) {
    private val database = EmpireDatabase.getInstance(application)
    private val repository = EmpireRepository(database)
    private val sessionManager = SessionManager()

    private val currentSection = MutableStateFlow(SidebarSection.DASHBOARD)
    private val backStack = MutableStateFlow<List<SidebarSection>>(emptyList())
    private val salesWindowDays = MutableStateFlow(14)
    private val bannerMessage = MutableStateFlow<String?>(null)
    private val isReady = MutableStateFlow(false)
    private val sessionRefresh = MutableStateFlow(0)

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            isReady.value = true
        }
    }

    private val commerceFlow = combine(
        repository.products,
        repository.productIdeas,
        repository.listings,
        repository.orders,
        repository.sales
    ) { products, ideas, listings, orders, sales ->
        CommerceSlice(products, ideas, listings, orders, sales)
    }

    private val intelligenceFlow = combine(
        repository.expenses,
        repository.keywords,
        repository.competitors,
        repository.agents,
        repository.agentTasks
    ) { expenses, keywords, competitors, agents, tasks ->
        IntelligenceSlice(expenses, keywords, competitors, agents, tasks)
    }

    private val governanceFlow = combine(
        repository.approvals,
        repository.reports,
        repository.settings,
        repository.customerMessages
    ) { approvals, reports, settings, messages ->
        GovernanceSlice(approvals, reports, settings, messages)
    }

    private val uiMetaFlow = combine(
        currentSection,
        backStack,
        salesWindowDays,
        bannerMessage,
        combine(isReady, sessionRefresh) { ready, tick -> ready to tick }
    ) { section, stack, window, banner, (ready, _) ->
        UiMetaSlice(section, stack, window, banner, ready)
    }

    val uiState: StateFlow<EmpireUiState> = combine(
        commerceFlow,
        intelligenceFlow,
        governanceFlow,
        uiMetaFlow
    ) { commerce, intel, gov, meta ->
        val approvalGate = gov.settings
            .firstOrNull { it.settingKey == "require_approval_publish" }
            ?.settingValue != "false"

        EmpireUiState(
            isLoading = !meta.isReady,
            currentSection = meta.section,
            backStack = meta.stack,
            salesWindowDays = meta.salesWindowDays,
            products = commerce.products,
            productIdeas = commerce.ideas,
            listings = commerce.listings,
            orders = commerce.orders,
            sales = commerce.sales,
            expenses = intel.expenses,
            keywords = intel.keywords,
            competitors = intel.competitors,
            agents = intel.agents,
            agentTasks = intel.tasks,
            approvals = gov.approvals,
            reports = gov.reports,
            settings = gov.settings,
            customerMessages = gov.messages,
            securityPosture = sessionManager.currentPosture(approvalGate),
            bannerMessage = meta.bannerMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = EmpireUiState()
    )

    fun navigateTo(section: SidebarSection) {
        if (currentSection.value == section) return
        backStack.value = (backStack.value + currentSection.value).takeLast(12)
        currentSection.value = section
    }

    fun navigateBack(): Boolean {
        val stack = backStack.value
        return if (stack.isNotEmpty()) {
            currentSection.value = stack.last()
            backStack.value = stack.dropLast(1)
            true
        } else if (currentSection.value != SidebarSection.DASHBOARD) {
            currentSection.value = SidebarSection.DASHBOARD
            true
        } else {
            false
        }
    }

    fun setSalesWindow(days: Int) {
        salesWindowDays.value = days
    }

    fun clearBanner() {
        bannerMessage.value = null
    }

    fun runAgentSchemaDryRun(agentId: String, payload: Map<String, String>, simulateProviderCall: Boolean) {
        viewModelScope.launch {
            val service = AgentRegistry.byId(agentId) ?: return@launch
            val result = if (simulateProviderCall) {
                service.runDryRunOrFailHonesty(payload)
            } else {
                service.validateInput(payload)
            }

            when (result) {
                is AgentExecutionResult.SchemaValidatedDryRun -> {
                    repository.recordAgentTask(
                        agentId = agentId,
                        taskTitle = "${service.displayName} Schema Dry-Run",
                        inputJson = result.validatedInputJson,
                        outputJson = """{"status":"VALIDATED_LOCAL_ONLY"}""",
                        status = "SCHEMA_VALIDATED_DRY_RUN",
                        errorMessage = null,
                        agentStatus = "STANDBY",
                        summary = result.diagnosticMessage
                    )
                    bannerMessage.value = result.diagnosticMessage
                }
                is AgentExecutionResult.ProviderNotConnected -> {
                    repository.recordAgentTask(
                        agentId = agentId,
                        taskTitle = "${service.displayName} Live Execution Attempt",
                        inputJson = payload.toString(),
                        outputJson = null,
                        status = "BLOCKED_NO_AI_PROVIDER",
                        errorMessage = result.message,
                        agentStatus = "STANDBY",
                        summary = result.message
                    )
                    bannerMessage.value = result.message
                }
                is AgentExecutionResult.ValidationError -> {
                    repository.recordAgentTask(
                        agentId = agentId,
                        taskTitle = "${service.displayName} Validation Error",
                        inputJson = payload.toString(),
                        outputJson = null,
                        status = "FAILED",
                        errorMessage = "${result.field}: ${result.message}",
                        agentStatus = "ERROR",
                        summary = "Validation failed on '${result.field}': ${result.message}"
                    )
                    bannerMessage.value = "Validation error: ${result.message}"
                }
            }
        }
    }

    fun addProduct(sku: String, title: String, category: String, price: Double, cost: Double, spec: String) {
        viewModelScope.launch {
            repository.addProduct(
                ProductEntity(
                    sku = sku,
                    title = title,
                    category = category,
                    priceUsd = price,
                    costUsd = cost,
                    status = "DRAFT",
                    formatSpec = spec,
                    isDemoData = false
                )
            )
            bannerMessage.value = "Saved draft product '$title' to local SQLite catalog."
        }
    }

    fun requestDeleteProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.requestDeleteProductApproval(product)
            bannerMessage.value = "Deletion requires approval. Ticket queued in Approval Center."
        }
    }

    fun addProductIdea(title: String, niche: String, demand: Int, competition: String, margin: Int, notes: String) {
        viewModelScope.launch {
            repository.addProductIdea(
                ProductIdeaEntity(
                    title = title,
                    niche = niche,
                    demandScore = demand.coerceIn(1, 100),
                    competitionLevel = competition,
                    estimatedMarginPct = margin.coerceIn(1, 99),
                    status = "BACKLOG",
                    notes = notes,
                    isDemoData = false
                )
            )
            bannerMessage.value = "Product idea saved to SQLite backlog."
        }
    }

    fun promoteIdea(idea: ProductIdeaEntity) {
        viewModelScope.launch {
            repository.promoteIdeaToProduct(idea)
            bannerMessage.value = "Promoted '${idea.title}' to Product Factory drafts."
        }
    }

    fun requestListingPublish(listing: ListingEntity) {
        viewModelScope.launch {
            repository.requestListingPublishApproval(listing)
            bannerMessage.value = "Publish gate enforced: sent '${listing.title}' to Approval Center."
        }
    }

    fun addKeyword(phrase: String, category: String, volume: Int, competition: Int, avgPrice: Double) {
        viewModelScope.launch {
            val opportunity = ((100 - competition.coerceIn(0, 100)) * 0.65 + (volume.coerceAtMost(40_000) / 400.0) * 0.35).toInt().coerceIn(1, 99)
            repository.addKeyword(
                KeywordEntity(
                    phrase = phrase,
                    category = category,
                    monthlySearchVolume = volume,
                    competitionScore = competition,
                    opportunityScore = opportunity,
                    avgPriceUsd = avgPrice,
                    trendDirection = "RISING",
                    isDemoData = false
                )
            )
            bannerMessage.value = "Added keyword '$phrase' to SQLite research index."
        }
    }

    fun addCompetitor(shopName: String, niche: String, monthlySales: Int, avgPrice: Double, listingsCount: Int) {
        viewModelScope.launch {
            repository.addCompetitor(
                CompetitorEntity(
                    shopName = shopName,
                    primaryNiche = niche,
                    estimatedMonthlySales = monthlySales,
                    avgPriceUsd = avgPrice,
                    activeListings = listingsCount,
                    rating = 4.8,
                    strengthNote = "Manually logged benchmark (no web scraping).",
                    isDemoData = false
                )
            )
            bannerMessage.value = "Competitor benchmark '$shopName' saved."
        }
    }

    fun addExpense(title: String, category: String, amount: Double) {
        viewModelScope.launch {
            repository.addExpense(
                ExpenseEntity(
                    title = title,
                    category = category,
                    amountUsd = amount,
                    billingCycle = "ONE_TIME",
                    isDemoData = false
                )
            )
            bannerMessage.value = "Recorded expense '$title' (\$$amount)."
        }
    }

    fun cycleOrderStatus(order: OrderEntity) {
        viewModelScope.launch {
            val next = when (order.fulfillmentStatus) {
                "NEW" -> "DIGITAL_DELIVERED"
                "DIGITAL_DELIVERED" -> "COMPLETED"
                else -> "NEW"
            }
            repository.updateOrderStatus(order.id, next)
            bannerMessage.value = "Updated ${order.orderNumber} -> $next."
        }
    }

    fun queueBuyerReply(message: CustomerMessageEntity, reply: String) {
        viewModelScope.launch {
            if (reply.isBlank()) return@launch
            repository.queueBuyerReplyForApproval(message, reply.trim())
            bannerMessage.value = "Buyer reply draft queued in Approval Center."
        }
    }

    fun queueApprovalRequest(agentId: String, actionType: String, targetTitle: String, preview: String, risk: String) {
        viewModelScope.launch {
            repository.submitApprovalRequest(
                ApprovalEntity(
                    requestedByAgentId = agentId,
                    actionType = actionType,
                    targetTitle = targetTitle,
                    payloadPreview = preview,
                    riskLevel = risk,
                    status = "PENDING"
                )
            )
            bannerMessage.value = "Approval ticket created for '$targetTitle'."
        }
    }

    fun resolveApproval(approval: ApprovalEntity, approved: Boolean, note: String?) {
        viewModelScope.launch {
            val posture = uiState.value.securityPosture
            if (!posture.sessionAuthenticated) {
                bannerMessage.value = "Operator session is locked. Unlock session in Settings to approve."
                return@launch
            }
            repository.resolveApproval(approval.id, approved, note?.takeIf { it.isNotBlank() })
            bannerMessage.value = if (approved) {
                "Approved '${approval.targetTitle}' (logged locally; external APIs disconnected)."
            } else {
                "Rejected '${approval.targetTitle}'."
            }
        }
    }

    fun generateSnapshotReport() {
        viewModelScope.launch {
            val state = uiState.value
            val summary = "Demo Revenue: \$${"%.2f".format(state.totalDemoRevenue)} across ${state.totalDemoOrders} orders | " +
                "Catalog SKUs: ${state.products.size} | Pending Approvals: ${state.pendingApprovalsCount} | " +
                "Etsy API: Disconnected | AI Provider: Disconnected."
            repository.createReport(
                title = "Empire Snapshot (${state.products.size} SKUs, ${state.pendingApprovalsCount} Pending Gates)",
                reportType = "EXECUTIVE_SUMMARY",
                summary = summary
            )
            bannerMessage.value = "Generated new SQLite executive snapshot report."
        }
    }

    fun toggleBooleanSetting(setting: SettingEntity) {
        viewModelScope.launch {
            val next = if (setting.settingValue == "true") "false" else "true"
            repository.upsertSetting(setting.settingKey, next, setting.category, setting.description)
            bannerMessage.value = "Updated '${setting.settingKey}' -> $next."
        }
    }

    fun toggleSessionLock() {
        val unlocked = sessionManager.toggleGovernanceSessionLock()
        sessionRefresh.value += 1
        bannerMessage.value = if (unlocked) "Operator governance session unlocked." else "Operator governance session locked."
    }

    fun resetDemoData() {
        viewModelScope.launch {
            repository.resetDemoData()
            bannerMessage.value = "Demo SQLite dataset restored to baseline."
        }
    }

    private data class CommerceSlice(
        val products: List<ProductEntity>,
        val ideas: List<ProductIdeaEntity>,
        val listings: List<ListingEntity>,
        val orders: List<OrderEntity>,
        val sales: List<SaleEntity>
    )

    private data class IntelligenceSlice(
        val expenses: List<ExpenseEntity>,
        val keywords: List<KeywordEntity>,
        val competitors: List<CompetitorEntity>,
        val agents: List<AgentEntity>,
        val tasks: List<AgentTaskEntity>
    )

    private data class GovernanceSlice(
        val approvals: List<ApprovalEntity>,
        val reports: List<ReportEntity>,
        val settings: List<SettingEntity>,
        val messages: List<CustomerMessageEntity>
    )

    private data class UiMetaSlice(
        val section: SidebarSection,
        val stack: List<SidebarSection>,
        val salesWindowDays: Int,
        val bannerMessage: String?,
        val isReady: Boolean
    )
}
