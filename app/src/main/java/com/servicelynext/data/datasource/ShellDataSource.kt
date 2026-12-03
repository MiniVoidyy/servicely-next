package com.servicelynext.data.datasource

import java.io.BufferedReader
import java.io.DataOutputStream
import java.io.InputStreamReader

data class ShellResult(
    val success: Boolean,
    val output: String,
    val error: String
)

class ShellDataSource {

    private const val SU = "su"

    fun run(command: String, root: Boolean = true): ShellResult {
        val process = try {
            Runtime.getRuntime().exec(if (root) SU else command)
        } catch (e: Exception) {
            return ShellResult(false, "", "Failed to start process: ${e.message}")
        }

        if (root) {
            process.outputStream.use { out ->
                DataOutputStream(out).use { dos ->
                    dos.writeBytes(command + "\n")
                    dos.writeBytes("exit\n")
                    dos.flush()
                }
            }
        }

        val outputBuilder = StringBuilder()
        val errorBuilder = StringBuilder()

        process.inputStream.bufferedReader().use { reader ->
            reader.lines().forEach { outputBuilder.append(it).append("\n") }
        }
        process.errorStream.bufferedReader().use { reader ->
            reader.lines().forEach { errorBuilder.append(it).append("\n") }
        }

        try {
            process.waitFor()
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
        }

        return ShellResult(
            success = process.exitValue() == 0 && errorBuilder.isNotEmpty().not(),
            output = outputBuilder.toString(),
            error = errorBuilder.toString()
        )
    }

    fun runList(command: String, root: Boolean = true): List<String> {
        return run(command, root).output.lines().filter { it.isNotBlank() }
    }

    private fun Boolean.not() = !this
}
