package com.servicelynext.domain.usecase

import com.servicelynext.data.datasource.ShellDataSource
import com.servicelynext.data.model.AppService
import com.servicelynext.data.model.ServiceGroup
import com.servicelynext.data.model.Wakelock
import kotlinx.coroutines.flow.Flow

class CheckRootUseCase(private val shell: ShellDataSource) {
    suspend fun invoke(): Boolean {
        val result = shell.run("su -c id", root = false)
        return result.output.contains("uid=0") || result.success
    }
}

class GetServicesUseCase(private val repo: ServiceRepository) {
    suspend fun invoke(showSystem: Boolean): Flow<List<AppService>> = repo.getServices(showSystem)
    suspend fun invokeByGroup(group: ServiceGroup): Flow<List<AppService>> = repo.getServicesByGroup(group)
}

class ToggleServiceUseCase(private val repo: ServiceRepository) {
    suspend fun invoke(packageName: String, enable: Boolean): Boolean = repo.toggleService(packageName, enable)
}

class BulkToggleUseCase(private val repo: ServiceRepository) {
    suspend fun invoke(packages: List<String>, enable: Boolean): Int = repo.bulkToggle(packages, enable)
    suspend fun invokeGroup(group: ServiceGroup, enable: Boolean): Int = repo.bulkToggleGroup(group, enable)
}

class GetWakelocksUseCase(private val repo: WakelockRepository) {
    suspend fun invoke(onlyPersistent: Boolean): Flow<List<Wakelock>> = repo.getWakelocks(onlyPersistent)
}

class ReleaseWakelockUseCase(private val repo: WakelockRepository) {
    suspend fun invoke(name: String): Boolean = repo.releaseWakelock(name)
    suspend fun invokeAll(): Int = repo.releaseAll()
}

class ApplyWakelockRuleUseCase(private val repo: WakelockRepository) {
    suspend fun invoke(wakelockName: String, action: String): Boolean = repo.applyWakelockRule(wakelockName, action)
}
