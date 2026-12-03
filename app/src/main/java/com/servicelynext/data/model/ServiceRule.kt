package com.servicelynext.data.model

data class ServiceRule(
    val id: String,
    val packageName: String,
    val action: RuleAction, // DISABLE or ENABLE
    val condition: RuleCondition, // ON_BOOT or ALWAYS
    val enabled: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)

enum class RuleAction { DISABLE, ENABLE }
enum class RuleCondition { ON_BOOT, ALWAYS }
