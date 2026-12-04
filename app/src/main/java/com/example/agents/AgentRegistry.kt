package com.example.agents

object AgentRegistry {
    val allServices: List<AiEmployeeAgent> = listOf(
        CeoAgentService(),
        ResearchAgentService(),
        ProductAgentService(),
        EbookAgentService(),
        DesignAgentService(),
        SeoAgentService(),
        SalesAgentService(),
        MarketingAgentService(),
        StoreManagerService()
    )

    fun byId(agentId: String): AiEmployeeAgent? =
        allServices.firstOrNull { it.agentId == agentId }
}
