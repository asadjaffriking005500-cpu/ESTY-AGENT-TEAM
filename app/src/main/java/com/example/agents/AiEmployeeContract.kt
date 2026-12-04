package com.example.agents

enum class AgentProviderState(val label: String) {
    DISCONNECTED_NO_PROVIDER("Provider Not Connected")
}

sealed class AgentExecutionResult {
    data class SchemaValidatedDryRun(
        val agentId: String,
        val validatedInputJson: String,
        val diagnosticMessage: String
    ) : AgentExecutionResult()

    data class ProviderNotConnected(
        val agentId: String,
        val errorCode: String = "AI_PROVIDER_DISCONNECTED",
        val message: String
    ) : AgentExecutionResult()

    data class ValidationError(
        val agentId: String,
        val field: String,
        val message: String
    ) : AgentExecutionResult()
}

interface AiEmployeeAgent {
    val agentId: String
    val displayName: String
    val roleTitle: String
    val responsibility: String
    val requiresHumanApproval: Boolean
    val approvalPolicy: String
    val providerState: AgentProviderState
        get() = AgentProviderState.DISCONNECTED_NO_PROVIDER
    val inputSchemaJson: String
    val outputSchemaJson: String
    val samplePayloadJson: String

    fun validateInput(payload: Map<String, String>): AgentExecutionResult

    suspend fun runDryRunOrFailHonesty(payload: Map<String, String>): AgentExecutionResult
}
