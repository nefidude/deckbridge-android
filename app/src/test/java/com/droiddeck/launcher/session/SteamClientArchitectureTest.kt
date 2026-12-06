package com.droiddeck.launcher.session

import org.junit.Assert.assertEquals
import org.junit.Test

class SteamClientArchitectureTest {
    @Test fun armV8WithoutAtomicsUsesX64() {
        assertEquals("x86_64", defaultFor("Features : fp asimd evtstrm aes pmull sha1 sha2 crc32 cpuid"))
    }

    @Test fun lseCapableArmKeepsNativeClient() {
        assertEquals("arm64", defaultFor("Features\t: fp asimd\tatomics crc32"))
    }

    @Test fun reportedCoreWithoutAtomicsNeedsFallback() {
        assertEquals("x86_64", defaultFor("Features : fp atomics\nFeatures : fp"))
    }

    @Test fun requiresExactFeatureToken() {
        assertEquals("x86_64", defaultFor("Features : fp atomics_extra"))
    }

    @Test fun missingOrEmptyFeaturesKeepExistingDefault() {
        for (cpuInfo in listOf("", "processor : 0", "Features", "Features : ")) {
            assertEquals("arm64", defaultFor(cpuInfo))
        }
    }

    @Test fun otherAbisKeepExistingDefaultWithoutReadingArmFeatures() {
        assertEquals("arm64", SteamClientArchitecture.defaultFor("x86_64") { error("unexpected read") })
    }

    private fun defaultFor(cpuInfo: String): String =
        SteamClientArchitecture.defaultFor("arm64-v8a") { cpuInfo }
}
