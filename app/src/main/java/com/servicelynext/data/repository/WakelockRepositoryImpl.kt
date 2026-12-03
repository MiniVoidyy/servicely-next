package com.servicelynext.data.repository

import com.servicelynext.data.datasource.ShellDataSource
import com.servicelynext.data.model.Wakelock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class WakelockRepositoryImpl(private val shell: ShellDataSource) : WakelockRepository {

    override suspend fun getWakelocks(onlyPersistent: Boolean): Flow<List<Wakelock>> = flow {
        emit(listWakelocks(onlyPersistent))
    }

    override suspend fun releaseWakelock(name: String): Boolean {
        val result = shell.run("dumpsys deviceidle force-idle", root = true)
        return result.success
    }

    override suspend fun releaseAll(): Int {
        val result = shell.run("dumpsys deviceidle force-idle", root = true)
        return if (result.success) 1 else 0
    }

    override suspend fun applyWakelockRule(wakelockName: String, action: String): Boolean {
        val cmd = when (action) {
            "RELEASE" -> "dumpsys deviceidle force-idle"
            else -> "dumpsys deviceidle whitelist +$wakelockName"
        }
        return shell.run(cmd, root = true).success
    }

    private fun listWakelocks(onlyPersistent: Boolean): List<Wakelock> {
        val result = shell.run("dumpsys power | grep -i wake", root = true)
        if (!result.success) return emptyList()
        return result.output.lines()
            .filter { it.isNotBlank() }
            .map { line ->
                Wakelock(name = line.trim(), count = 0, expireTime = 0, persistent = onlyPersistent)
            }
    }
}
