package com.droiddeck.launcher.session

internal object SteamClientArchitecture {
    private val whitespace = Regex("\\s+")

    fun defaultFor(primaryAbi: String?, readCpuInfo: () -> String): String {
        if (primaryAbi != "arm64-v8a") return "arm64"

        val hasCoreWithoutLse = readCpuInfo().lineSequence().any { line ->
            if (line.substringBefore(':').trim() != "Features") return@any false
            val features = line.substringAfter(':', "").trim()
            features.isNotEmpty() && "atomics" !in features.split(whitespace)
        }
        // Valve's ARM64 client emits LSE instructions, which older ARM64 CPUs cannot execute.
        return if (hasCoreWithoutLse) "x86_64" else "arm64"
    }
}
