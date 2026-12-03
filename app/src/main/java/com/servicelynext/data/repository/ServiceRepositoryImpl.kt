package com.servicelynext.data.repository

import com.servicelynext.data.datasource.ShellDataSource
import com.servicelynext.data.local.preferences.AppPreferences
import com.servicelynext.data.model.AppService
import com.servicelynext.data.model.ServiceGroup
import com.servicelynext.data.model.Wakelock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ServiceRepositoryImpl(
    private val shell: ShellDataSource,
    private val prefs: AppPreferences
) : ServiceRepository {

    override suspend fun getServices(showSystem: Boolean): Flow<List<AppService>> = flow {
        emit(listServices(showSystem))
    }

    override suspend fun getServicesByGroup(group: ServiceGroup): Flow<List<AppService>> = flow {
        emit(listServices(true).filter { it.packageName in group.packageNames })
    }

    override suspend fun toggleService(packageName: String, enable: Boolean): Boolean {
        val cmd = if (enable) "pm enable $packageName" else "pm disable $packageName"
        return shell.run(cmd, root = true).success
    }

    override suspend fun bulkToggle(packages: List<String>, enable: Boolean): Int {
        var success = 0
        for (pkg in packages) {
            if (toggleService(pkg, enable)) success++
        }
        return success
    }

    override suspend fun bulkToggleGroup(group: ServiceGroup, enable: Boolean): Int =
        bulkToggle(group.packageNames, enable)

    private fun listServices(showSystem: Boolean): List<AppService> {
        val result = shell.run("pm list packages -s", root = true)
        if (!result.success) return emptyList()
        return result.output.lines()
            .mapNotNull { line ->
                val pkg = line.removePrefix("package:").trim()
                if (!showSystem && isSystemPackage(pkg)) null else AppService(
                    packageName = pkg,
                    name = pkg.substringAfterLast('.').capitalize(),
                    enabled = true,
                    running = false,
                    system = isSystemPackage(pkg),
                    category = categorize(pkg)
                )
            }
            .toList()
    }

    private fun isSystemPackage(pkg: String): Boolean =
        pkg.startsWith("com.android.") || pkg.startsWith("android.") ||
            pkg.startsWith("com.google.android.") || pkg.startsWith("com.samsung.")

    private fun categorize(pkg: String): String {
        return when {
            pkg.contains("location") || pkg.contains("gps") -> "location"
            pkg.contains("wifi") || pkg.contains("net") || pkg.contains("connectivity") -> "network"
            pkg.contains("sensor") -> "sensor"
            pkg.contains("account") || pkg.contains("sync") -> "account"
            pkg.startsWith("com.android.") || pkg.startsWith("android.") -> "system"
            else -> "other"
        }
    }
}
