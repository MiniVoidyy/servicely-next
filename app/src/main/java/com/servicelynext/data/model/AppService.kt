package com.servicelynext.data.model

data class AppService(
    val packageName: String,
    val name: String,
    val enabled: Boolean,
    val running: Boolean,
    val system: Boolean,
    val category: String = "other",
    val uid: Int = 0,
    val versionCode: Int = 0,
    val installTime: Long = 0
)

enum class ServiceCategory {
    SYSTEM, NETWORK, LOCATION, SENSOR, ACCOUNT, OTHER
}
