package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sku: String,
    val title: String,
    val category: String, // DIGITAL_PLANNER, EBOOK, PRINTABLE, DESIGN_PACK
    val priceUsd: Double,
    val costUsd: Double,
    val status: String, // DRAFT, READY_FOR_APPROVAL, ACTIVE_DEMO
    val formatSpec: String,
    val isDemoData: Boolean = true,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "product_ideas")
data class ProductIdeaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val niche: String,
    val demandScore: Int, // 0..100
    val competitionLevel: String, // LOW, MEDIUM, HIGH
    val estimatedMarginPct: Int,
    val status: String, // BACKLOG, VALIDATED, PROMOTED
    val notes: String,
    val isDemoData: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "listings")
data class ListingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: Long,
    val etsyListingId: String, // "DEMO-LOCAL-..." until real Etsy API connected
    val title: String,
    val tagsCsv: String,
    val priceUsd: Double,
    val seoScore: Int, // 0..100
    val state: String, // DRAFT, PENDING_APPROVAL, DEMO_PUBLISHED, PAUSED
    val viewsCount: Int,
    val favoritesCount: Int,
    val isDemoData: Boolean = true,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderNumber: String,
    val buyerAlias: String,
    val productTitle: String,
    val quantity: Int,
    val totalUsd: Double,
    val etsyFeesUsd: Double,
    val fulfillmentStatus: String, // NEW, DIGITAL_DELIVERED, SHIPPED, COMPLETED
    val isDemoData: Boolean = true,
    val orderedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "sales")
data class SaleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateLabel: String, // e.g., "Nov 21"
    val dayIndex: Int, // 1..30 chronological
    val grossRevenueUsd: Double,
    val netProfitUsd: Double,
    val ordersCount: Int,
    val conversionRatePct: Double,
    val channel: String, // ETSY_ORGANIC, ETSY_ADS, DIRECT
    val isDemoData: Boolean = true
)

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // ETSY_FEES, AD_SPEND, SOFTWARE, COGS
    val amountUsd: Double,
    val billingCycle: String, // PER_ORDER, MONTHLY, ONE_TIME
    val isDemoData: Boolean = true,
    val recordedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "keywords")
data class KeywordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val phrase: String,
    val category: String,
    val monthlySearchVolume: Int,
    val competitionScore: Int, // 0..100 (lower is easier)
    val opportunityScore: Int, // 0..100
    val avgPriceUsd: Double,
    val trendDirection: String, // RISING, STEADY, SEASONAL
    val isDemoData: Boolean = true
)

@Entity(tableName = "competitors")
data class CompetitorEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val shopName: String,
    val primaryNiche: String,
    val estimatedMonthlySales: Int,
    val avgPriceUsd: Double,
    val activeListings: Int,
    val rating: Double,
    val strengthNote: String,
    val isDemoData: Boolean = true
)

@Entity(tableName = "agents")
data class AgentEntity(
    @PrimaryKey val agentId: String,
    val displayName: String,
    val roleTitle: String,
    val responsibility: String,
    val providerStatus: String, // NOT_CONNECTED (never fake live AI)
    val taskStatus: String, // STANDBY, QUEUED, AWAITING_APPROVAL, ERROR
    val requiresApproval: Boolean,
    val lastActivitySummary: String,
    val lastRunAt: Long? = null
)

@Entity(tableName = "agent_tasks")
data class AgentTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val agentId: String,
    val taskTitle: String,
    val inputPayloadJson: String,
    val outputPayloadJson: String?,
    val status: String, // SCHEMA_VALIDATED_DRY_RUN, BLOCKED_NO_AI_PROVIDER, PENDING_APPROVAL, FAILED
    val errorMessage: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "approvals")
data class ApprovalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val requestedByAgentId: String,
    val actionType: String, // PUBLISH_LISTING, UPDATE_PRICE, DELETE_LISTING, LAUNCH_CAMPAIGN, SEND_BUYER_REPLY
    val targetTitle: String,
    val payloadPreview: String,
    val riskLevel: String, // LOW, MEDIUM, HIGH
    val status: String, // PENDING, APPROVED, REJECTED
    val reviewerNote: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val resolvedAt: Long? = null
)

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val reportType: String, // EXECUTIVE_SUMMARY, SEO_AUDIT, PROFIT_BREAKDOWN, AGENT_READINESS
    val summaryText: String,
    val isDemoData: Boolean = true,
    val generatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "settings")
data class SettingEntity(
    @PrimaryKey val settingKey: String,
    val settingValue: String,
    val category: String, // SECURITY, GOVERNANCE, STORE, UI
    val description: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "customer_messages")
data class CustomerMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buyerAlias: String,
    val orderNumber: String,
    val subject: String,
    val messageBody: String,
    val draftReply: String?,
    val status: String, // UNREAD, DRAFT_PENDING_APPROVAL, SENT_DEMO
    val isDemoData: Boolean = true,
    val receivedAt: Long = System.currentTimeMillis()
)
