package com.litter.android.state

import org.junit.Assert.assertEquals
import org.junit.Test

class VoiceRuntimeControllerTest {
    @Test
    fun realtimeDisabledErrorExplainsHostFix() {
        val message = userFacingVoiceError(
            "server error -32600: thread abc does not support realtime conversation",
        )

        assertEquals(
            "Realtime voice is disabled on this server. Enable it on the host and restart Codex.",
            message,
        )
    }

    @Test
    fun blankStartErrorUsesFallback() {
        assertEquals(
            "Could not connect realtime audio.",
            userFacingVoiceError("  ", "Could not connect realtime audio."),
        )
    }

    @Test
    fun avasVersionErrorExplainsHostFix() {
        assertEquals(
            "This server's ChatGPT connection requires realtime v1. Update the host voice configuration and restart Codex.",
            userFacingVoiceError("failed to start realtime conversation: AVAS realtime calls require realtime v1"),
        )
    }

    @Test
    fun usefulServerErrorIsPreserved() {
        assertEquals(
            "account login required",
            userFacingVoiceError(IllegalStateException("account login required")),
        )
    }
}
