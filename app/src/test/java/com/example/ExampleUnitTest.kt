package com.example

import com.example.agents.AgentExecutionResult
import com.example.agents.AgentRegistry
import com.example.data.local.DemoSeedData
import com.example.security.SessionManager
import com.example.ui.navigation.SidebarSection
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun all_20_sidebar_sections_are_unique_and_ordered() {
        val sections = SidebarSection.entries
        assertEquals(20, sections.size)
        assertEquals(20, sections.map { it.routeId }.distinct().size)
        assertEquals((1..20).toList(), sections.map { it.number })
    }

    @Test
    fun all_9_ai_agents_validate_schemas_and_never_fake_live_ai() = runBlocking {
        assertEquals(9, AgentRegistry.allServices.size)

        val ceo = AgentRegistry.byId("ceo_agent")!!
        val valid = ceo.validateInput(mapOf("objective" to "Expand digital planners", "targetMarginPct" to "82"))
        assertTrue(valid is AgentExecutionResult.SchemaValidatedDryRun)

        val liveAttempt = ceo.runDryRunOrFailHonesty(mapOf("objective" to "Expand digital planners", "targetMarginPct" to "82"))
        assertTrue(liveAttempt is AgentExecutionResult.ProviderNotConnected)

        val invalid = ceo.validateInput(mapOf("objective" to "hi", "targetMarginPct" to "5"))
        assertTrue(invalid is AgentExecutionResult.ValidationError)

        val seo = AgentRegistry.byId("seo_agent")!!
        assertTrue(seo.validateInput(mapOf("listingTitle" to "Valid Title", "tagsCount" to "13")) is AgentExecutionResult.SchemaValidatedDryRun)
        assertTrue(seo.validateInput(mapOf("listingTitle" to "Valid Title", "tagsCount" to "18")) is AgentExecutionResult.ValidationError)
    }

    @Test
    fun security_posture_defaults_to_disconnected_and_gated() {
        val session = SessionManager()
        val posture = session.currentPosture(approvalGateEnforced = true)
        assertFalse(posture.etsyOAuthConfigured)
        assertFalse(posture.aiProviderConfigured)
        assertTrue(posture.secretsStayServerSide)
        assertTrue(posture.scrapingProhibited)
        assertTrue(posture.approvalGateEnforced)
        assertTrue(posture.sessionAuthenticated)

        assertFalse(session.toggleGovernanceSessionLock())
        assertTrue(session.toggleGovernanceSessionLock())
    }

    @Test
    fun demo_seed_data_marks_records_explicitly() {
        assertTrue(DemoSeedData.products().all { it.isDemoData })
        assertTrue(DemoSeedData.sales().all { it.isDemoData })
        assertEquals(9, DemoSeedData.agents().size)
        assertTrue(DemoSeedData.agents().all { it.providerStatus == "NOT_CONNECTED" })
    }
}
