package com.example.data.repository

import com.example.data.local.*
import kotlinx.coroutines.flow.Flow

class EmpireRepository(private val db: EmpireDatabase) {
    val products: Flow<List<ProductEntity>> = db.productDao().observeAll()
    val productIdeas: Flow<List<ProductIdeaEntity>> = db.productIdeaDao().observeAll()
    val listings: Flow<List<ListingEntity>> = db.listingDao().observeAll()
    val orders: Flow<List<OrderEntity>> = db.orderDao().observeAll()
    val sales: Flow<List<SaleEntity>> = db.saleDao().observeAll()
    val expenses: Flow<List<ExpenseEntity>> = db.expenseDao().observeAll()
    val keywords: Flow<List<KeywordEntity>> = db.keywordDao().observeAll()
    val competitors: Flow<List<CompetitorEntity>> = db.competitorDao().observeAll()
    val agents: Flow<List<AgentEntity>> = db.agentDao().observeAll()
    val agentTasks: Flow<List<AgentTaskEntity>> = db.agentTaskDao().observeAll()
    val approvals: Flow<List<ApprovalEntity>> = db.approvalDao().observeAll()
    val reports: Flow<List<ReportEntity>> = db.reportDao().observeAll()
    val settings: Flow<List<SettingEntity>> = db.settingDao().observeAll()
    val customerMessages: Flow<List<CustomerMessageEntity>> = db.customerMessageDao().observeAll()

    suspend fun ensureSeeded() {
        if (db.agentDao().count() == 0 && db.productDao().count() == 0) {
            seedAllDemoData()
        }
    }

    suspend fun resetDemoData() {
        db.productDao().clearAll()
        db.productIdeaDao().clearAll()
        db.listingDao().clearAll()
        db.orderDao().clearAll()
        db.saleDao().clearAll()
        db.expenseDao().clearAll()
        db.keywordDao().clearAll()
        db.competitorDao().clearAll()
        db.agentDao().clearAll()
        db.agentTaskDao().clearAll()
        db.approvalDao().clearAll()
        db.reportDao().clearAll()
        db.settingDao().clearAll()
        db.customerMessageDao().clearAll()
        seedAllDemoData()
    }

    private suspend fun seedAllDemoData() {
        val now = System.currentTimeMillis()
        db.productDao().insertAll(DemoSeedData.products())
        db.productIdeaDao().insertAll(DemoSeedData.productIdeas())
        db.listingDao().insertAll(DemoSeedData.listings())
        db.orderDao().insertAll(DemoSeedData.orders(now))
        db.saleDao().insertAll(DemoSeedData.sales())
        db.expenseDao().insertAll(DemoSeedData.expenses())
        db.keywordDao().insertAll(DemoSeedData.keywords())
        db.competitorDao().insertAll(DemoSeedData.competitors())
        db.agentDao().insertAll(DemoSeedData.agents())
        db.agentTaskDao().insertAll(DemoSeedData.agentTasks(now))
        db.approvalDao().insertAll(DemoSeedData.approvals(now))
        db.reportDao().insertAll(DemoSeedData.reports(now))
        db.settingDao().insertAll(DemoSeedData.settings())
        db.customerMessageDao().insertAll(DemoSeedData.customerMessages(now))
    }

    suspend fun addProduct(product: ProductEntity): Long = db.productDao().insert(product)

    suspend fun requestDeleteProductApproval(product: ProductEntity) {
        db.approvalDao().insert(
            ApprovalEntity(
                requestedByAgentId = "store_manager",
                actionType = "DELETE_PRODUCT",
                targetTitle = "Delete Product: ${product.title}",
                payloadPreview = "SKU: ${product.sku} | Requires human approval before deletion.",
                riskLevel = "HIGH",
                status = "PENDING"
            )
        )
    }

    suspend fun addProductIdea(idea: ProductIdeaEntity): Long = db.productIdeaDao().insert(idea)

    suspend fun promoteIdeaToProduct(idea: ProductIdeaEntity) {
        db.productIdeaDao().updateStatus(idea.id, "PROMOTED")
        db.productDao().insert(
            ProductEntity(
                sku = "EE-NEW-${100 + idea.id}",
                title = idea.title,
                category = "DIGITAL_PLANNER",
                priceUsd = 22.00,
                costUsd = 1.25,
                status = "DRAFT",
                formatSpec = "Promoted from Idea Backlog (${idea.niche})",
                isDemoData = false
            )
        )
    }

    suspend fun requestListingPublishApproval(listing: ListingEntity) {
        db.listingDao().updateState(listing.id, "PENDING_APPROVAL")
        db.approvalDao().insert(
            ApprovalEntity(
                requestedByAgentId = "store_manager",
                actionType = "PUBLISH_LISTING",
                targetTitle = "Publish Listing: ${listing.title}",
                payloadPreview = "SEO Score: ${listing.seoScore}/100 | Price: \$${"%.2f".format(listing.priceUsd)} | Etsy API: Disconnected (Dry-Run)",
                riskLevel = "HIGH",
                status = "PENDING"
            )
        )
    }

    suspend fun addKeyword(keyword: KeywordEntity): Long = db.keywordDao().insert(keyword)

    suspend fun addCompetitor(competitor: CompetitorEntity): Long = db.competitorDao().insert(competitor)

    suspend fun addExpense(expense: ExpenseEntity): Long = db.expenseDao().insert(expense)

    suspend fun updateOrderStatus(orderId: Long, status: String) =
        db.orderDao().updateFulfillmentStatus(orderId, status)

    suspend fun submitApprovalRequest(approval: ApprovalEntity): Long =
        db.approvalDao().insert(approval)

    suspend fun resolveApproval(id: Long, approved: Boolean, note: String?) {
        db.approvalDao().resolve(
            id = id,
            status = if (approved) "APPROVED" else "REJECTED",
            note = note
        )
    }

    suspend fun recordAgentTask(
        agentId: String,
        taskTitle: String,
        inputJson: String,
        outputJson: String?,
        status: String,
        errorMessage: String?,
        agentStatus: String,
        summary: String
    ) {
        val now = System.currentTimeMillis()
        db.agentTaskDao().insert(
            AgentTaskEntity(
                agentId = agentId,
                taskTitle = taskTitle,
                inputPayloadJson = inputJson,
                outputPayloadJson = outputJson,
                status = status,
                errorMessage = errorMessage,
                createdAt = now
            )
        )
        db.agentDao().updateExecutionState(agentId, agentStatus, summary, now)
    }

    suspend fun createReport(title: String, reportType: String, summary: String): Long =
        db.reportDao().insert(
            ReportEntity(
                title = title,
                reportType = reportType,
                summaryText = summary,
                isDemoData = true
            )
        )

    suspend fun upsertSetting(key: String, value: String, category: String, description: String) {
        db.settingDao().upsert(
            SettingEntity(
                settingKey = key,
                settingValue = value,
                category = category,
                description = description
            )
        )
    }

    suspend fun queueBuyerReplyForApproval(message: CustomerMessageEntity, replyText: String) {
        db.customerMessageDao().saveDraft(message.id, replyText, "DRAFT_PENDING_APPROVAL")
        db.approvalDao().insert(
            ApprovalEntity(
                requestedByAgentId = "store_manager",
                actionType = "SEND_BUYER_REPLY",
                targetTitle = "Reply to ${message.buyerAlias} (${message.orderNumber})",
                payloadPreview = replyText.take(140),
                riskLevel = "MEDIUM",
                status = "PENDING"
            )
        )
    }
}
