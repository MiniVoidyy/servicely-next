package com.servicelynext.data.model

data class WakelockRule(
    val id: String,
    val wakelockName: String,
    val action: WakelockRuleAction, // RELEASE or BLOCK
    val condition: RuleCondition, // ON_BOOT, IDLE, ALWAYS
    val enabled: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)

enum class WakelockRuleAction { RELEASE, BLOCK }

data class RuleLog(
    val id: String,
    val target: String,
    val action: String,
    val timestamp: Long,
    val success: Boolean
)
