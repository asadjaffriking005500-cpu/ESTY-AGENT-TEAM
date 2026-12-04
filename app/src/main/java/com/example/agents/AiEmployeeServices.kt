package com.example.agents

class CeoAgentService : AiEmployeeAgent {
    override val agentId = "ceo_agent"
    override val displayName = "CEO Agent"
    override val roleTitle = "Executive Strategist"
    override val responsibility = "Coordinates cross-agent priorities, revenue targets, risk thresholds, and human approval escalation."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Strategic pivots, budget caps, and catalog-wide launches require operator sign-off."
    override val inputSchemaJson = """{"type":"object","required":["objective","targetMarginPct"],"properties":{"objective":{"type":"string"},"targetMarginPct":{"type":"number","minimum":20,"maximum":98}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"priorities":{"type":"array"},"approvalRequests":{"type":"array"},"riskFlags":{"type":"array"}}}"""
    override val samplePayloadJson = """{"objective":"Expand Q1 digital ledger catalog","targetMarginPct":"82"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val objective = payload["objective"]?.trim().orEmpty()
        val margin = payload["targetMarginPct"]?.toIntOrNull()
        if (objective.length < 5) {
            return AgentExecutionResult.ValidationError(agentId, "objective", "Objective must be at least 5 characters.")
        }
        if (margin == null || margin !in 20..98) {
            return AgentExecutionResult.ValidationError(agentId, "targetMarginPct", "Target margin must be between 20 and 98.")
        }
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"objective":"$objective","targetMarginPct":$margin}""",
            diagnosticMessage = "Input schema valid. Live reasoning paused until AI provider is connected."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "CEO Agent schema validated, but live AI execution is blocked: no AI provider connected."
        )
    }
}

class ResearchAgentService : AiEmployeeAgent {
    override val agentId = "research_agent"
    override val displayName = "Research Agent"
    override val roleTitle = "Market Intelligence"
    override val responsibility = "Evaluates Etsy niche demand, keyword volume, seasonality, and competitor price bands via authorized APIs only."
    override val requiresHumanApproval = false
    override val approvalPolicy = "Read-only research outputs; zero shop mutations."
    override val inputSchemaJson = """{"type":"object","required":["nicheSeed"],"properties":{"nicheSeed":{"type":"string"},"maxCompetition":{"type":"integer"}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"keywordOpportunities":{"type":"array"},"competitorBenchmarks":{"type":"array"}}}"""
    override val samplePayloadJson = """{"nicheSeed":"adhd digital planner","maxCompetition":"55"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val seed = payload["nicheSeed"]?.trim().orEmpty()
        if (seed.length < 3) {
            return AgentExecutionResult.ValidationError(agentId, "nicheSeed", "Provide a niche seed of at least 3 characters.")
        }
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"nicheSeed":"$seed","maxCompetition":${payload["maxCompetition"]?.toIntOrNull() ?: 60}}""",
            diagnosticMessage = "Research input validated. Zero scraping enforced; awaiting Etsy API & AI provider."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Research Agent blocked: AI provider & Etsy Open API v3 are not connected."
        )
    }
}

class ProductAgentService : AiEmployeeAgent {
    override val agentId = "product_agent"
    override val displayName = "Product Agent"
    override val roleTitle = "Product Architect"
    override val responsibility = "Converts validated niche ideas into SKU specifications, deliverable manifests, and cost/pricing targets."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Publishing new product SKUs to storefront drafts requires human approval."
    override val inputSchemaJson = """{"type":"object","required":["ideaTitle","category","targetPriceUsd"],"properties":{"ideaTitle":{"type":"string"},"category":{"type":"string"},"targetPriceUsd":{"type":"number"}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"skuBlueprint":{"type":"object"},"deliverables":{"type":"array"}}}"""
    override val samplePayloadJson = """{"ideaTitle":"Tax Ledger Hub","category":"PRINTABLE","targetPriceUsd":"29.00"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val title = payload["ideaTitle"]?.trim().orEmpty()
        val price = payload["targetPriceUsd"]?.toDoubleOrNull()
        if (title.isEmpty()) return AgentExecutionResult.ValidationError(agentId, "ideaTitle", "Idea title is required.")
        if (price == null || price <= 0.0) return AgentExecutionResult.ValidationError(agentId, "targetPriceUsd", "Target price must be > 0.")
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"ideaTitle":"$title","category":"${payload["category"] ?: "DIGITAL_PLANNER"}","targetPriceUsd":$price}""",
            diagnosticMessage = "Product specification schema validated locally."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Product Agent ready for provider connection; cannot synthesize copy without AI provider."
        )
    }
}

class EbookAgentService : AiEmployeeAgent {
    override val agentId = "ebook_agent"
    override val displayName = "eBook Agent"
    override val roleTitle = "Publishing Strategist"
    override val responsibility = "Structures digital eBook chapters, learning outcomes, bonus checklists, and EPUB/PDF specs."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Final manuscript & listing bundle publishing requires human review."
    override val inputSchemaJson = """{"type":"object","required":["topic","targetAudience","chapterCount"],"properties":{"topic":{"type":"string"},"targetAudience":{"type":"string"},"chapterCount":{"type":"integer"}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"outline":{"type":"array"},"companionAssets":{"type":"array"}}}"""
    override val samplePayloadJson = """{"topic":"Pinterest Traffic for Etsy","targetAudience":"Digital Sellers","chapterCount":"8"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val topic = payload["topic"]?.trim().orEmpty()
        val chapters = payload["chapterCount"]?.toIntOrNull() ?: 0
        if (topic.length < 4) return AgentExecutionResult.ValidationError(agentId, "topic", "Topic must be at least 4 characters.")
        if (chapters !in 3..30) return AgentExecutionResult.ValidationError(agentId, "chapterCount", "Chapter count must be 3..30.")
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"topic":"$topic","chapterCount":$chapters}""",
            diagnosticMessage = "eBook Studio outline schema valid."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "eBook Agent cannot draft chapters until an AI provider is connected."
        )
    }
}

class DesignAgentService : AiEmployeeAgent {
    override val agentId = "design_agent"
    override val displayName = "Design Agent"
    override val roleTitle = "Visual & Mockup Director"
    override val responsibility = "Defines Etsy thumbnail aspect ratios (4:3 / 1:1), typography hierarchy, and mockup gallery sequences."
    override val requiresHumanApproval = false
    override val approvalPolicy = "Generates local design briefs; asset upload requires Store Manager approval."
    override val inputSchemaJson = """{"type":"object","required":["productSku","aspectRatio"],"properties":{"productSku":{"type":"string"},"aspectRatio":{"type":"string"}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"slides":{"type":"array"},"paletteHex":{"type":"array"}}}"""
    override val samplePayloadJson = """{"productSku":"EE-PLN-001","aspectRatio":"4:3"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val sku = payload["productSku"]?.trim().orEmpty()
        if (sku.isEmpty()) return AgentExecutionResult.ValidationError(agentId, "productSku", "Product SKU is required.")
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"productSku":"$sku","aspectRatio":"${payload["aspectRatio"] ?: "4:3"}"}""",
            diagnosticMessage = "Design brief schema verified."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Design Agent provider disconnected. Connect an AI provider to generate creative directions."
        )
    }
}

class SeoAgentService : AiEmployeeAgent {
    override val agentId = "seo_agent"
    override val displayName = "SEO Agent"
    override val roleTitle = "Search & Tag Optimizer"
    override val responsibility = "Enforces Etsy 140-char titles, 13 unique tags (<=20 chars each), and category attribute completeness."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Live listing title/tag updates require Approval Center confirmation."
    override val inputSchemaJson = """{"type":"object","required":["listingTitle","tagsCount"],"properties":{"listingTitle":{"type":"string","maxLength":140},"tagsCount":{"type":"integer","maximum":13}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"optimizedTitle":{"type":"string"},"tags":{"type":"array"},"seoScore":{"type":"integer"}}}"""
    override val samplePayloadJson = """{"listingTitle":"2027 ADHD Digital Planner","tagsCount":"13"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val title = payload["listingTitle"]?.trim().orEmpty()
        val tagsCount = payload["tagsCount"]?.toIntOrNull() ?: 0
        if (title.isEmpty() || title.length > 140) {
            return AgentExecutionResult.ValidationError(agentId, "listingTitle", "Title must be 1..140 characters.")
        }
        if (tagsCount !in 1..13) {
            return AgentExecutionResult.ValidationError(agentId, "tagsCount", "Etsy supports 1..13 tags.")
        }
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"listingTitle":"$title","tagsCount":$tagsCount}""",
            diagnosticMessage = "Etsy SEO constraints (<=140 chars, <=13 tags) validated locally."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "SEO Agent local constraints passed; AI keyword generation requires a connected provider."
        )
    }
}

class SalesAgentService : AiEmployeeAgent {
    override val agentId = "sales_agent"
    override val displayName = "Sales Agent"
    override val roleTitle = "Revenue & Conversion Analyst"
    override val responsibility = "Monitors conversion funnels, AOV, Etsy fee impact, and pricing elasticity recommendations."
    override val requiresHumanApproval = false
    override val approvalPolicy = "Analytics read-only; price change proposals route to Approval Center."
    override val inputSchemaJson = """{"type":"object","required":["windowDays"],"properties":{"windowDays":{"type":"integer","enum":[7,14,30,90]}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"netMarginPct":{"type":"number"},"pricingProposals":{"type":"array"}}}"""
    override val samplePayloadJson = """{"windowDays":"14"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val days = payload["windowDays"]?.toIntOrNull()
        if (days !in listOf(7, 14, 30, 90)) {
            return AgentExecutionResult.ValidationError(agentId, "windowDays", "Window must be 7, 14, 30, or 90 days.")
        }
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"windowDays":$days}""",
            diagnosticMessage = "Sales telemetry window schema valid."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Sales Agent AI forecasting disconnected. Deterministic Profit Calculator remains active locally."
        )
    }
}

class MarketingAgentService : AiEmployeeAgent {
    override val agentId = "marketing_agent"
    override val displayName = "Marketing Agent"
    override val roleTitle = "Growth & Campaign Lead"
    override val responsibility = "Drafts coupon campaigns, Etsy Ads daily bid caps, and Pinterest traffic sequences."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Every ad spend cap or promotional coupon launch requires human approval."
    override val inputSchemaJson = """{"type":"object","required":["campaignName","dailyBudgetUsd"],"properties":{"campaignName":{"type":"string"},"dailyBudgetUsd":{"type":"number","minimum":0}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"campaignPlan":{"type":"object"},"estimatedRoas":{"type":"number"}}}"""
    override val samplePayloadJson = """{"campaignName":"Q1 Bundle Launch","dailyBudgetUsd":"10.00"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val name = payload["campaignName"]?.trim().orEmpty()
        val budget = payload["dailyBudgetUsd"]?.toDoubleOrNull()
        if (name.length < 3) return AgentExecutionResult.ValidationError(agentId, "campaignName", "Campaign name too short.")
        if (budget == null || budget < 0.0) return AgentExecutionResult.ValidationError(agentId, "dailyBudgetUsd", "Budget must be >= 0.")
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"campaignName":"$name","dailyBudgetUsd":$budget}""",
            diagnosticMessage = "Campaign budget guardrails validated."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Marketing Agent cannot generate ad copy without a connected AI provider."
        )
    }
}

class StoreManagerService : AiEmployeeAgent {
    override val agentId = "store_manager"
    override val displayName = "Store Manager"
    override val roleTitle = "Shop & Fulfillment Guardian"
    override val responsibility = "Manages Etsy OAuth2 sync state, order SLA tracking, buyer reply drafts, and destructive-action locks."
    override val requiresHumanApproval = true
    override val approvalPolicy = "Strictly blocks publishing, deleting, or sending buyer replies without operator approval."
    override val inputSchemaJson = """{"type":"object","required":["action","targetId"],"properties":{"action":{"type":"string"},"targetId":{"type":"string"}}}"""
    override val outputSchemaJson = """{"type":"object","properties":{"approvalTicketId":{"type":"string"},"guardStatus":{"type":"string"}}}"""
    override val samplePayloadJson = """{"action":"SYNC_READ_ONLY","targetId":"DEMO-SHOP"}"""

    override fun validateInput(payload: Map<String, String>): AgentExecutionResult {
        val action = payload["action"]?.trim().orEmpty()
        val target = payload["targetId"]?.trim().orEmpty()
        if (action.isEmpty() || target.isEmpty()) {
            return AgentExecutionResult.ValidationError(agentId, "action", "Action and targetId are required.")
        }
        return AgentExecutionResult.SchemaValidatedDryRun(
            agentId = agentId,
            validatedInputJson = """{"action":"$action","targetId":"$target"}""",
            diagnosticMessage = "Store Manager guardrails verified. Etsy API remains disconnected."
        )
    }

    override suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult {
        val validation = validateInput(payload)
        if (validation is AgentExecutionResult.ValidationError) return validation
        return AgentExecutionResult.ProviderNotConnected(
            agentId = agentId,
            message = "Store Manager operational sync disabled: Etsy OAuth2 & AI provider not connected."
        )
    }
}
