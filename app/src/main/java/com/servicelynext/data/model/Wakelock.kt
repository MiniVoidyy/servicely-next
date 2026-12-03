package com.servicelynext.data.model

data class Wakelock(
    val name: String,
    val count: Int,
    val expireTime: Long,
    val persistent: Boolean,
    val packageName: String? = null
)
