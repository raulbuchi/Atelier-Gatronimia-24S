package com.example.core.firebase

import org.junit.Assert.assertEquals
import org.junit.Test

class ChefAiModelConfigTest {

    @Test
    fun acceptsGeminiModelNamesFromRemoteConfig() {
        assertEquals("gemini-4-neon", ChefAiModelConfig.resolve("gemini-4-neon"))
        assertEquals("gemini-3.5-flash-lite", ChefAiModelConfig.resolve("  gemini-3.5-flash-lite "))
    }

    @Test
    fun invalidOrMissingValuesFallBackToDefault() {
        listOf(null, "", "   ", "gpt-5", "Gemini 4", "gemini-", "gemini-4; rm -rf").forEach {
            assertEquals("valor: $it", ChefAiModelConfig.DEFAULT_MODEL, ChefAiModelConfig.resolve(it))
        }
    }

    @Test
    fun withoutFirebase_modelNameIsTheDefault() {
        assertEquals("gemini-3.8-flash", ChefAiModelConfig.modelName())
    }
}
