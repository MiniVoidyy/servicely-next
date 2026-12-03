package com.servicelynext.data.model

data class ServiceGroup(
    val id: String,
    val name: String,
    val packageNames: List<String>,
    val color: Int = 0xFF6366F1,
    val icon: String = "group",
    val createdAt: Long = System.currentTimeMillis()
)
