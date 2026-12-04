package com.example.data.local

object DemoSeedData {
    private const val HOUR_MS = 3_600_000L

    fun products(): List<ProductEntity> = listOf(
        ProductEntity(
            sku = "EE-PLN-001",
            title = "2027 Executive ADHD Digital Planner (GoodNotes & Notion)",
            category = "DIGITAL_PLANNER",
            priceUsd = 24.00,
            costUsd = 1.20,
            status = "ACTIVE_DEMO",
            formatSpec = "Hyperlinked PDF + 480-Page Dark & Light Templates"
        ),
        ProductEntity(
            sku = "EE-EBK-002",
            title = "Faceless Pinterest & Etsy Traffic Playbook eBook",
            category = "EBOOK",
            priceUsd = 19.00,
            costUsd = 0.85,
            status = "ACTIVE_DEMO",
            formatSpec = "92-Page EPUB + Canva Editable Workbook"
        ),
        ProductEntity(
            sku = "EE-DSN-003",
            title = "Minimalist Botanical Wall Art Printables (Set of 12)",
            category = "DESIGN_PACK",
            priceUsd = 14.50,
            costUsd = 0.60,
            status = "ACTIVE_DEMO",
            formatSpec = "300 DPI PNG / SVG / 5 Aspect Ratios"
        ),
        ProductEntity(
            sku = "EE-PLN-004",
            title = "Small Business Bookkeeping & Tax Ledger Spreadsheet",
            category = "PRINTABLE",
            priceUsd = 29.00,
            costUsd = 1.10,
            status = "READY_FOR_APPROVAL",
            formatSpec = "Google Sheets + Excel Automated Macros"
        ),
        ProductEntity(
            sku = "EE-EBK-005",
            title = "Sourdough & Artisan Fermentation Field Guide eBook",
            category = "EBOOK",
            priceUsd = 16.00,
            costUsd = 0.75,
            status = "DRAFT",
            formatSpec = "64-Page Illustrated PDF + Recipe Cards"
        ),
        ProductEntity(
            sku = "EE-DSN-006",
            title = "Luxury Dark Aesthetic Social Media Mockup Kit",
            category = "DESIGN_PACK",
            priceUsd = 32.00,
            costUsd = 1.50,
            status = "ACTIVE_DEMO",
            formatSpec = "45 PSD & Canva Smart Frames"
        )
    )

    fun productIdeas(): List<ProductIdeaEntity> = listOf(
        ProductIdeaEntity(
            title = "Wedding Vendor & Budget Command Hub (Notion)",
            niche = "Wedding Planning Digital",
            demandScore = 94,
            competitionLevel = "MEDIUM",
            estimatedMarginPct = 89,
            status = "VALIDATED",
            notes = "Strong Q1-Q3 search seasonality; bundle with printable seating chart."
        ),
        ProductIdeaEntity(
            title = "AI Prompt Library for Handmade Jewelry Sellers",
            niche = "Seller Tools & eBooks",
            demandScore = 88,
            competitionLevel = "LOW",
            estimatedMarginPct = 92,
            status = "VALIDATED",
            notes = "Low saturation keyword cluster with high buyer intent."
        ),
        ProductIdeaEntity(
            title = "Kids Chore & Allowance Gamified Chart Bundle",
            niche = "Family Printables",
            demandScore = 81,
            competitionLevel = "HIGH",
            estimatedMarginPct = 84,
            status = "BACKLOG",
            notes = "Requires distinctive illustrated theme to stand out."
        ),
        ProductIdeaEntity(
            title = "Solopreneur SOP & Delegation Playbook eBook",
            niche = "Business eBooks",
            demandScore = 90,
            competitionLevel = "LOW",
            estimatedMarginPct = 91,
            status = "PROMOTED",
            notes = "Promoted into eBook Studio outline pipeline."
        )
    )

    fun listings(): List<ListingEntity> = listOf(
        ListingEntity(
            productId = 1,
            etsyListingId = "DEMO-1849201",
            title = "2027 ADHD Digital Planner, GoodNotes iPad Planner, Hyperlinked Daily Weekly Hub",
            tagsCsv = "adhd planner, goodnotes planner, ipad planner, digital planner, productivity",
            priceUsd = 24.00,
            seoScore = 93,
            state = "DEMO_PUBLISHED",
            viewsCount = 4120,
            favoritesCount = 618
        ),
        ListingEntity(
            productId = 2,
            etsyListingId = "DEMO-1849218",
            title = "Etsy & Pinterest Traffic Guide eBook, Digital Marketing Playbook + Workbook",
            tagsCsv = "etsy traffic ebook, pinterest guide, digital product guide, seller workbook",
            priceUsd = 19.00,
            seoScore = 87,
            state = "DEMO_PUBLISHED",
            viewsCount = 2640,
            favoritesCount = 342
        ),
        ListingEntity(
            productId = 3,
            etsyListingId = "DEMO-1849255",
            title = "Botanical Line Art Printable Set of 12, Minimalist Sage & Gold Wall Decor",
            tagsCsv = "botanical printable, minimalist wall art, gallery wall set, digital download",
            priceUsd = 14.50,
            seoScore = 79,
            state = "DEMO_PUBLISHED",
            viewsCount = 1980,
            favoritesCount = 215
        ),
        ListingEntity(
            productId = 4,
            etsyListingId = "DRAFT-LOCAL-004",
            title = "Small Business Bookkeeping Spreadsheet, Automated Profit & Tax Tracker",
            tagsCsv = "bookkeeping sheet, small business tracker, tax ledger, etsy seller sheet",
            priceUsd = 29.00,
            seoScore = 91,
            state = "PENDING_APPROVAL",
            viewsCount = 0,
            favoritesCount = 0
        )
    )

    fun orders(now: Long): List<OrderEntity> = listOf(
        OrderEntity(
            orderNumber = "DEMO-ORD-9401",
            buyerAlias = "Claire M.",
            productTitle = "2027 Executive ADHD Digital Planner",
            quantity = 1,
            totalUsd = 24.00,
            etsyFeesUsd = 2.78,
            fulfillmentStatus = "DIGITAL_DELIVERED",
            orderedAt = now - 2 * HOUR_MS
        ),
        OrderEntity(
            orderNumber = "DEMO-ORD-9400",
            buyerAlias = "Marcus V.",
            productTitle = "Luxury Dark Aesthetic Social Media Mockup Kit",
            quantity = 1,
            totalUsd = 32.00,
            etsyFeesUsd = 3.49,
            fulfillmentStatus = "DIGITAL_DELIVERED",
            orderedAt = now - 5 * HOUR_MS
        ),
        OrderEntity(
            orderNumber = "DEMO-ORD-9399",
            buyerAlias = "Elena R.",
            productTitle = "Faceless Pinterest & Etsy Traffic Playbook eBook",
            quantity = 2,
            totalUsd = 38.00,
            etsyFeesUsd = 4.06,
            fulfillmentStatus = "COMPLETED",
            orderedAt = now - 11 * HOUR_MS
        ),
        OrderEntity(
            orderNumber = "DEMO-ORD-9398",
            buyerAlias = "Devon K.",
            productTitle = "Minimalist Botanical Wall Art Printables",
            quantity = 1,
            totalUsd = 14.50,
            etsyFeesUsd = 1.83,
            fulfillmentStatus = "COMPLETED",
            orderedAt = now - 20 * HOUR_MS
        ),
        OrderEntity(
            orderNumber = "DEMO-ORD-9397",
            buyerAlias = "Sofia L.",
            productTitle = "2027 Executive ADHD Digital Planner",
            quantity = 1,
            totalUsd = 24.00,
            etsyFeesUsd = 2.78,
            fulfillmentStatus = "NEW",
            orderedAt = now - 26 * HOUR_MS
        )
    )

    fun sales(): List<SaleEntity> = listOf(
        SaleEntity(dateLabel = "Nov 21", dayIndex = 1, grossRevenueUsd = 312.0, netProfitUsd = 241.0, ordersCount = 13, conversionRatePct = 3.1, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 22", dayIndex = 2, grossRevenueUsd = 368.5, netProfitUsd = 286.0, ordersCount = 15, conversionRatePct = 3.4, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 23", dayIndex = 3, grossRevenueUsd = 295.0, netProfitUsd = 224.0, ordersCount = 12, conversionRatePct = 2.9, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 24", dayIndex = 4, grossRevenueUsd = 442.0, netProfitUsd = 344.5, ordersCount = 18, conversionRatePct = 3.8, channel = "ETSY_ADS"),
        SaleEntity(dateLabel = "Nov 25", dayIndex = 5, grossRevenueUsd = 510.0, netProfitUsd = 398.0, ordersCount = 21, conversionRatePct = 4.2, channel = "ETSY_ADS"),
        SaleEntity(dateLabel = "Nov 26", dayIndex = 6, grossRevenueUsd = 478.0, netProfitUsd = 372.0, ordersCount = 19, conversionRatePct = 3.9, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 27", dayIndex = 7, grossRevenueUsd = 594.0, netProfitUsd = 468.0, ordersCount = 24, conversionRatePct = 4.5, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 28", dayIndex = 8, grossRevenueUsd = 640.0, netProfitUsd = 502.0, ordersCount = 26, conversionRatePct = 4.7, channel = "ETSY_ADS"),
        SaleEntity(dateLabel = "Nov 29", dayIndex = 9, grossRevenueUsd = 552.0, netProfitUsd = 431.0, ordersCount = 22, conversionRatePct = 4.1, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Nov 30", dayIndex = 10, grossRevenueUsd = 688.0, netProfitUsd = 544.0, ordersCount = 28, conversionRatePct = 4.9, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Dec 01", dayIndex = 11, grossRevenueUsd = 724.0, netProfitUsd = 576.0, ordersCount = 30, conversionRatePct = 5.1, channel = "ETSY_ADS"),
        SaleEntity(dateLabel = "Dec 02", dayIndex = 12, grossRevenueUsd = 695.0, netProfitUsd = 548.0, ordersCount = 27, conversionRatePct = 4.8, channel = "DIRECT"),
        SaleEntity(dateLabel = "Dec 03", dayIndex = 13, grossRevenueUsd = 812.0, netProfitUsd = 649.0, ordersCount = 33, conversionRatePct = 5.4, channel = "ETSY_ORGANIC"),
        SaleEntity(dateLabel = "Dec 04", dayIndex = 14, grossRevenueUsd = 875.5, netProfitUsd = 699.0, ordersCount = 35, conversionRatePct = 5.6, channel = "ETSY_ORGANIC")
    )

    fun expenses(): List<ExpenseEntity> = listOf(
        ExpenseEntity(title = "Etsy 6.5% Transaction & Payment Fees (Demo Cycle)", category = "ETSY_FEES", amountUsd = 842.60, billingCycle = "PER_ORDER"),
        ExpenseEntity(title = "Etsy Ads Testing Budget (Simulated)", category = "AD_SPEND", amountUsd = 285.00, billingCycle = "MONTHLY"),
        ExpenseEntity(title = "Design & Mockup Font Licensing", category = "SOFTWARE", amountUsd = 48.00, billingCycle = "MONTHLY"),
        ExpenseEntity(title = "Digital Delivery CDN & Storage Allocation", category = "COGS", amountUsd = 19.50, billingCycle = "MONTHLY")
    )

    fun keywords(): List<KeywordEntity> = listOf(
        KeywordEntity(phrase = "adhd digital planner 2027", category = "Planners", monthlySearchVolume = 28400, competitionScore = 44, opportunityScore = 91, avgPriceUsd = 22.50, trendDirection = "RISING"),
        KeywordEntity(phrase = "small business bookkeeping spreadsheet", category = "Spreadsheets", monthlySearchVolume = 19200, competitionScore = 38, opportunityScore = 93, avgPriceUsd = 27.00, trendDirection = "STEADY"),
        KeywordEntity(phrase = "faceless marketing ebook", category = "eBooks", monthlySearchVolume = 14800, competitionScore = 31, opportunityScore = 89, avgPriceUsd = 18.00, trendDirection = "RISING"),
        KeywordEntity(phrase = "dark aesthetic mockup bundle", category = "Design", monthlySearchVolume = 9600, competitionScore = 26, opportunityScore = 87, avgPriceUsd = 31.00, trendDirection = "RISING"),
        KeywordEntity(phrase = "botanical minimalist wall art set", category = "Printables", monthlySearchVolume = 36500, competitionScore = 76, opportunityScore = 64, avgPriceUsd = 12.90, trendDirection = "SEASONAL")
    )

    fun competitors(): List<CompetitorEntity> = listOf(
        CompetitorEntity(shopName = "NordicStudioDigital (Demo)", primaryNiche = "Minimalist Planners", estimatedMonthlySales = 1420, avgPriceUsd = 21.50, activeListings = 84, rating = 4.9, strengthNote = "Strong carousel preview videos and 5-star social proof."),
        CompetitorEntity(shopName = "LedgerCraftCo (Demo)", primaryNiche = "Business Spreadsheets", estimatedMonthlySales = 980, avgPriceUsd = 28.00, activeListings = 42, rating = 4.8, strengthNote = "High bundle AOV with video walkthroughs."),
        CompetitorEntity(shopName = "AtelierBotanicaArt (Demo)", primaryNiche = "Wall Printables", estimatedMonthlySales = 2150, avgPriceUsd = 11.80, activeListings = 310, rating = 4.9, strengthNote = "Aggressive seasonal catalog volume.")
    )

    fun agents(): List<AgentEntity> = listOf(
        AgentEntity("ceo_agent", "CEO Agent", "Executive Strategist", "Coordinates cross-agent priorities, revenue targets, and human approval escalation.", "NOT_CONNECTED", "STANDBY", true, "Initialized executive schema & awaiting AI provider connection."),
        AgentEntity("research_agent", "Research Agent", "Market Intelligence", "Analyzes Etsy niche demand, search trends, and competitor pricing gaps.", "NOT_CONNECTED", "STANDBY", false, "Schema validated. Ready for market intelligence provider."),
        AgentEntity("product_agent", "Product Agent", "Product Architect", "Transforms validated niches into structured product specifications & SKU bundles.", "NOT_CONNECTED", "STANDBY", true, "Schema validated. Product factory pipeline idle."),
        AgentEntity("ebook_agent", "eBook Agent", "Publishing Strategist", "Generates eBook chapter outlines, reader workbooks, and digital guide specs.", "NOT_CONNECTED", "STANDBY", true, "eBook Studio schema loaded. Provider not connected."),
        AgentEntity("design_agent", "Design Agent", "Visual & Mockup Director", "Defines aspect ratios, listing gallery blueprints, and mockup asset checklists.", "NOT_CONNECTED", "STANDBY", false, "Design spec validator ready."),
        AgentEntity("seo_agent", "SEO Agent", "Search & Tag Optimizer", "Structures 13-tag Etsy sets, title keyword density, and attribute mapping.", "NOT_CONNECTED", "STANDBY", true, "Tag schema rules enforced locally."),
        AgentEntity("sales_agent", "Sales Agent", "Revenue & Conversion Analyst", "Audits AOV, conversion funnels, and fee-adjusted margin projections.", "NOT_CONNECTED", "STANDBY", false, "Read-only margin formulas active."),
        AgentEntity("marketing_agent", "Marketing Agent", "Growth & Campaign Lead", "Prepares coupon schedules, Etsy Ads bid caps, and Pinterest pin plans.", "NOT_CONNECTED", "STANDBY", true, "Campaign proposals gated behind Approval Center."),
        AgentEntity("store_manager", "Store Manager", "Shop & Fulfillment Guardian", "Enforces shop policy safety, OAuth2 scope guards, and buyer reply drafts.", "NOT_CONNECTED", "STANDBY", true, "Etsy API disconnected; read-only safety lock active.")
    )

    fun agentTasks(now: Long): List<AgentTaskEntity> = listOf(
        AgentTaskEntity(
            agentId = "ceo_agent",
            taskTitle = "Validate Q4 Digital Margin & Launch Queue",
            inputPayloadJson = "{\"targetMarginPct\":82,\"maxPendingApprovals\":10}",
            outputPayloadJson = null,
            status = "BLOCKED_NO_AI_PROVIDER",
            errorMessage = "No AI provider connected. Connect an AI provider in Settings to execute live reasoning.",
            createdAt = now - 3 * HOUR_MS
        ),
        AgentTaskEntity(
            agentId = "seo_agent",
            taskTitle = "Schema Check: 13-Tag Structure for EE-PLN-004",
            inputPayloadJson = "{\"sku\":\"EE-PLN-004\",\"maxTags\":13,\"maxTagChars\":20}",
            outputPayloadJson = "{\"validated\":true,\"ruleCheck\":\"PASSED_LOCAL_SCHEMA\"}",
            status = "SCHEMA_VALIDATED_DRY_RUN",
            errorMessage = null,
            createdAt = now - 6 * HOUR_MS
        ),
        AgentTaskEntity(
            agentId = "store_manager",
            taskTitle = "Verify OAuth2 PKCE & Approval Gate Readiness",
            inputPayloadJson = "{\"requireHumanApprovalForPublish\":true,\"requireHumanApprovalForDelete\":true}",
            outputPayloadJson = "{\"approvalGate\":\"ENFORCED\",\"etsyConnection\":\"NOT_CONNECTED\"}",
            status = "SCHEMA_VALIDATED_DRY_RUN",
            errorMessage = null,
            createdAt = now - 9 * HOUR_MS
        )
    )

    fun approvals(now: Long): List<ApprovalEntity> = listOf(
        ApprovalEntity(
            requestedByAgentId = "store_manager",
            actionType = "PUBLISH_LISTING",
            targetTitle = "Publish Draft: Small Business Bookkeeping & Tax Ledger",
            payloadPreview = "Price: \$29.00 | 13 Tags Validated | Target: Etsy Drafts Queue (Demo)",
            riskLevel = "HIGH",
            status = "PENDING",
            createdAt = now - 2 * HOUR_MS
        ),
        ApprovalEntity(
            requestedByAgentId = "marketing_agent",
            actionType = "LAUNCH_CAMPAIGN",
            targetTitle = "Enable 15% Bundle Coupon for Planner + eBook",
            payloadPreview = "Discount: 15% | Budget Cap: \$0 (Organic Promo) | Duration: 14 days",
            riskLevel = "MEDIUM",
            status = "PENDING",
            createdAt = now - 4 * HOUR_MS
        ),
        ApprovalEntity(
            requestedByAgentId = "seo_agent",
            actionType = "UPDATE_PRICE",
            targetTitle = "Adjust Botanical Wall Art Set from \$12.50 -> \$14.50",
            payloadPreview = "Estimated Net Margin Lift: +\$1.82/order after Etsy 6.5% fee",
            riskLevel = "MEDIUM",
            status = "APPROVED",
            reviewerNote = "Approved locally for demo catalog benchmark.",
            createdAt = now - 24 * HOUR_MS,
            resolvedAt = now - 18 * HOUR_MS
        )
    )

    fun reports(now: Long): List<ReportEntity> = listOf(
        ReportEntity(
            title = "Executive Empire Readiness & Demo Financial Snapshot",
            reportType = "EXECUTIVE_SUMMARY",
            summaryText = "Demo 14-day gross revenue stands at \$7,986.00 with 313 simulated orders and 78.6% estimated net margin after Etsy fees. Live Etsy OAuth2 and AI provider integrations remain disconnected pending Milestone 2 credentials.",
            generatedAt = now - 4 * HOUR_MS
        ),
        ReportEntity(
            title = "SEO & Keyword Opportunity Audit (Local SQLite)",
            reportType = "SEO_AUDIT",
            summaryText = "Top opportunity cluster: 'small business bookkeeping spreadsheet' (Opportunity 93/100, Competition 38/100). Recommended focus on high-margin digital ledgers and ADHD productivity bundles.",
            generatedAt = now - 12 * HOUR_MS
        ),
        ReportEntity(
            title = "Zero-Trust Security & Approval Governance Audit",
            reportType = "AGENT_READINESS",
            summaryText = "All 9 modular AI employee services registered with explicit I/O schemas. Publish, delete, price change, and buyer message actions strictly gated behind Approval Center.",
            generatedAt = now - 28 * HOUR_MS
        )
    )

    fun settings(): List<SettingEntity> = listOf(
        SettingEntity("require_approval_publish", "true", "GOVERNANCE", "Require explicit human approval before publishing any listing."),
        SettingEntity("require_approval_delete", "true", "GOVERNANCE", "Require explicit human approval before deleting shop data or listings."),
        SettingEntity("require_approval_pricing", "true", "GOVERNANCE", "Require approval before modifying live listing prices or discounts."),
        SettingEntity("session_lock_enabled", "true", "SECURITY", "Enforce operator session verification for high-risk actions."),
        SettingEntity("etsy_connection_mode", "DISCONNECTED_DEMO_ONLY", "STORE", "Etsy Open API v3 connection state (no fake connections)."),
        SettingEntity("ai_provider_mode", "DISCONNECTED_SCHEMA_ONLY", "SECURITY", "AI provider status (schemas active, zero fabricated responses)."),
        SettingEntity("show_demo_banners", "true", "UI", "Display clear DEMO DATA banners until real Etsy data is connected.")
    )

    fun customerMessages(now: Long): List<CustomerMessageEntity> = listOf(
        CustomerMessageEntity(
            buyerAlias = "Claire M.",
            orderNumber = "DEMO-ORD-9401",
            subject = "Question about importing GoodNotes dark template",
            messageBody = "Hi! Just purchased the 2027 ADHD Planner—do I unzip the file before importing into GoodNotes 6?",
            draftReply = "Hi Claire! Thank you for your order. Yes, please tap the downloaded ZIP once in your iPad Files app to extract the PDF, then tap Share -> Open in GoodNotes. Happy to help if needed!",
            status = "DRAFT_PENDING_APPROVAL",
            receivedAt = now - HOUR_MS
        ),
        CustomerMessageEntity(
            buyerAlias = "Marcus V.",
            orderNumber = "DEMO-ORD-9400",
            subject = "Commercial license inquiry for mockup kit",
            messageBody = "Can I use the dark aesthetic mockups for client portfolio previews?",
            draftReply = null,
            status = "UNREAD",
            receivedAt = now - 3 * HOUR_MS
        )
    )
}
