package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.agents.AgentExecutionResult
import com.example.agents.AgentRegistry
import com.example.data.local.EmpireDatabase
import com.example.data.repository.EmpireRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Etsy Empire`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Etsy Empire", appName)
    }

    @Test
    fun `all 9 modular AI agents validate schemas and report disconnected provider honestly`() = runBlocking {
        assertEquals(9, AgentRegistry.allServices.size)

        val ceo = AgentRegistry.byId("ceo_agent")!!
        val valid = ceo.validateInput(mapOf("objective" to "Expand digital planners", "targetMarginPct" to "82"))
        assertTrue(valid is AgentExecutionResult.SchemaValidatedDryRun)

        val liveAttempt = ceo.runDryRunOrFailHonesty(mapOf("objective" to "Expand digital planners", "targetMarginPct" to "82"))
        assertTrue(liveAttempt is AgentExecutionResult.ProviderNotConnected)

        val invalid = ceo.validateInput(mapOf("objective" to "hi", "targetMarginPct" to "5"))
        assertTrue(invalid is AgentExecutionResult.ValidationError)
    }

    @Test
    fun `room database seeds demo data and resolves approval tickets`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, EmpireDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = EmpireRepository(db)

        repo.ensureSeeded()
        assertEquals(6, repo.products.first().size)
        assertEquals(9, repo.agents.first().size)
        assertEquals(14, repo.sales.first().size)
        assertEquals(3, repo.approvals.first().size)

        val pending = repo.approvals.first().first { it.status == "PENDING" }
        repo.resolveApproval(pending.id, approved = true, note = "Verified in test")
        val updated = repo.approvals.first().first { it.id == pending.id }
        assertEquals("APPROVED", updated.status)

        db.close()
    }
}
