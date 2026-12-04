package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.EmpireSidebarContent
import com.example.ui.components.StatusBadge
import com.example.ui.navigation.SidebarSection
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.EmpireUiState
import com.example.ui.viewmodel.EmpireViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmpireApp(
    viewModel: EmpireViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.bannerMessage) {
        val msg = state.bannerMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearBanner()
        }
    }

    if (state.currentSection != SidebarSection.DASHBOARD) {
        BackHandler {
            viewModel.navigateBack()
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyVoid)
    ) {
        val showPersistentSidebar = maxWidth >= 720.dp

        if (showPersistentSidebar) {
            Row(modifier = Modifier.fillMaxSize()) {
                EmpireSidebarContent(
                    currentSection = state.currentSection,
                    pendingApprovalsCount = state.pendingApprovalsCount,
                    onSelectSection = { viewModel.navigateTo(it) },
                    modifier = Modifier
                        .width(268.dp)
                        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Bottom + WindowInsetsSides.Start))
                )
                VerticalDivider(color = NavyCardBorder)
                MainWorkspaceScaffold(
                    state = state,
                    showMenuButton = false,
                    onOpenDrawer = {},
                    onNavigate = { viewModel.navigateTo(it) },
                    snackbarHostState = snackbarHostState,
                    viewModel = viewModel,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(
                        drawerContainerColor = NavyDeep,
                        modifier = Modifier.width(288.dp)
                    ) {
                        EmpireSidebarContent(
                            currentSection = state.currentSection,
                            pendingApprovalsCount = state.pendingApprovalsCount,
                            onSelectSection = { section ->
                                viewModel.navigateTo(section)
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Bottom))
                        )
                    }
                }
            ) {
                MainWorkspaceScaffold(
                    state = state,
                    showMenuButton = true,
                    onOpenDrawer = { scope.launch { drawerState.open() } },
                    onNavigate = { viewModel.navigateTo(it) },
                    snackbarHostState = snackbarHostState,
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainWorkspaceScaffold(
    state: EmpireUiState,
    showMenuButton: Boolean,
    onOpenDrawer: () -> Unit,
    onNavigate: (SidebarSection) -> Unit,
    snackbarHostState: SnackbarHostState,
    viewModel: EmpireViewModel,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        containerColor = NavyVoid,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            Surface(
                color = NavyDeep,
                border = BorderStroke(1.dp, NavyCardBorder.copy(alpha = 0.7f))
            ) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = NavyDeep,
                        titleContentColor = TextPrimary
                    ),
                    navigationIcon = {
                        if (showMenuButton) {
                            IconButton(
                                onClick = onOpenDrawer,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("open_sidebar_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Menu,
                                    contentDescription = "Open navigation sidebar",
                                    tint = EmpireGold
                                )
                            }
                        }
                    },
                    title = {
                        Column {
                            Text(
                                text = state.currentSection.title,
                                style = MaterialTheme.typography.titleLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Etsy Empire AI • ${state.currentSection.group.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    },
                    actions = {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = EmpireGoldTint,
                            border = BorderStroke(1.dp, EmpireGold.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .padding(end = 12.dp)
                                .minimumInteractiveComponentSize()
                                .clickable { onNavigate(SidebarSection.APPROVAL_CENTER) }
                                .testTag("topbar_approvals_chip")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.VerifiedUser,
                                    contentDescription = "Approval Center",
                                    tint = EmpireGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "${state.pendingApprovalsCount}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmpireGold
                                )
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = EmpirePurple)
            }
        } else {
            val contentMod = Modifier
                .fillMaxSize()
                .padding(innerPadding)

            when (state.currentSection) {
                SidebarSection.DASHBOARD -> DashboardScreen(
                    state = state,
                    onNavigate = onNavigate,
                    onSelectSalesWindow = { viewModel.setSalesWindow(it) },
                    onQueueRecommendationApproval = { agent, title, desc ->
                        viewModel.queueApprovalRequest(agent, "RECOMMENDATION_ACTION", title, desc, "MEDIUM")
                    },
                    modifier = contentMod
                )
                SidebarSection.CEO_COMMAND_CENTER -> CeoCommandCenterScreen(
                    state = state,
                    onNavigate = onNavigate,
                    onRunCeoDryRun = { obj, margin ->
                        viewModel.runAgentSchemaDryRun(
                            "ceo_agent",
                            mapOf("objective" to obj, "targetMarginPct" to margin),
                            simulateProviderCall = false
                        )
                    },
                    onGenerateReport = { viewModel.generateSnapshotReport() },
                    modifier = contentMod
                )
                SidebarSection.AI_EMPLOYEES -> AiEmployeesScreen(
                    state = state,
                    onRunAgentAction = { agentId, payload, attemptProvider ->
                        viewModel.runAgentSchemaDryRun(agentId, payload, attemptProvider)
                    },
                    modifier = contentMod
                )
                SidebarSection.MARKET_RESEARCH -> MarketResearchScreen(
                    state = state,
                    onAddKeyword = { p, c, v, comp, avg -> viewModel.addKeyword(p, c, v, comp, avg) },
                    modifier = contentMod
                )
                SidebarSection.COMPETITOR_RESEARCH -> CompetitorResearchScreen(
                    state = state,
                    onAddCompetitor = { s, n, ms, ap, lc -> viewModel.addCompetitor(s, n, ms, ap, lc) },
                    modifier = contentMod
                )
                SidebarSection.PRODUCT_IDEAS -> ProductIdeasScreen(
                    state = state,
                    onAddIdea = { t, n, d, c, m, notes -> viewModel.addProductIdea(t, n, d, c, m, notes) },
                    onPromoteIdea = { viewModel.promoteIdea(it) },
                    modifier = contentMod
                )
                SidebarSection.PRODUCT_FACTORY -> ProductFactoryScreen(
                    state = state,
                    onAddProduct = { sku, t, cat, p, c, spec -> viewModel.addProduct(sku, t, cat, p, c, spec) },
                    onRequestDeleteProduct = { viewModel.requestDeleteProduct(it) },
                    modifier = contentMod
                )
                SidebarSection.EBOOK_STUDIO -> EbookStudioScreen(
                    state = state,
                    onRunEbookSchemaCheck = { topic, audience, chapters ->
                        viewModel.runAgentSchemaDryRun(
                            "ebook_agent",
                            mapOf("topic" to topic, "targetAudience" to audience, "chapterCount" to chapters),
                            simulateProviderCall = false
                        )
                    },
                    modifier = contentMod
                )
                SidebarSection.DESIGN_STUDIO -> DesignStudioScreen(
                    state = state,
                    onRunDesignSchemaCheck = { sku, ratio ->
                        viewModel.runAgentSchemaDryRun(
                            "design_agent",
                            mapOf("productSku" to sku, "aspectRatio" to ratio),
                            simulateProviderCall = false
                        )
                    },
                    modifier = contentMod
                )
                SidebarSection.SEO_MANAGER -> SeoManagerScreen(
                    state = state,
                    onRunSeoSchemaCheck = { title, count ->
                        viewModel.runAgentSchemaDryRun(
                            "seo_agent",
                            mapOf("listingTitle" to title, "tagsCount" to count),
                            simulateProviderCall = false
                        )
                    },
                    modifier = contentMod
                )
                SidebarSection.LISTING_MANAGER -> ListingManagerScreen(
                    state = state,
                    onRequestPublishListing = { viewModel.requestListingPublish(it) },
                    modifier = contentMod
                )
                SidebarSection.ETSY_STORE -> EtsyStoreScreen(state = state, modifier = contentMod)
                SidebarSection.ORDERS -> OrdersScreen(
                    state = state,
                    onCycleOrderStatus = { viewModel.cycleOrderStatus(it) },
                    modifier = contentMod
                )
                SidebarSection.CUSTOMER_MESSAGES -> CustomerMessagesScreen(
                    state = state,
                    onQueueBuyerReply = { msg, reply -> viewModel.queueBuyerReply(msg, reply) },
                    modifier = contentMod
                )
                SidebarSection.SALES_ANALYTICS -> SalesAnalyticsScreen(state = state, modifier = contentMod)
                SidebarSection.PROFIT_CALCULATOR -> ProfitCalculatorScreen(
                    state = state,
                    onAddExpense = { t, c, a -> viewModel.addExpense(t, c, a) },
                    modifier = contentMod
                )
                SidebarSection.MARKETING_CENTER -> MarketingCenterScreen(
                    state = state,
                    onQueueCampaignApproval = { agent, title, preview ->
                        viewModel.queueApprovalRequest(agent, "LAUNCH_CAMPAIGN", title, preview, "MEDIUM")
                    },
                    modifier = contentMod
                )
                SidebarSection.REPORTS -> ReportsScreen(
                    state = state,
                    onGenerateSnapshotReport = { viewModel.generateSnapshotReport() },
                    modifier = contentMod
                )
                SidebarSection.APPROVAL_CENTER -> ApprovalCenterScreen(
                    state = state,
                    onResolveApproval = { item, approved, note -> viewModel.resolveApproval(item, approved, note) },
                    modifier = contentMod
                )
                SidebarSection.SETTINGS -> SettingsScreen(
                    state = state,
                    onToggleSetting = { viewModel.toggleBooleanSetting(it) },
                    onToggleSessionLock = { viewModel.toggleSessionLock() },
                    onResetDemoData = { viewModel.resetDemoData() },
                    modifier = contentMod
                )
            }
        }
    }
}
