package com.example.core.firebase

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.remoteconfig.remoteConfig

/**
 * Nome do modelo Gemini usado pelo Chef IA, controlado pelo Firebase Remote Config
 * (parâmetro [KEY_MODEL]) para trocar de modelo — ex.: para a família Gemini 4 — sem publicar
 * uma nova versão. Sem Firebase configurado, ou com um valor inválido, usa [DEFAULT_MODEL].
 */
object ChefAiModelConfig {

    const val KEY_MODEL = "chef_ai_model"
    const val DEFAULT_MODEL = "gemini-3.8-flash"

    private const val TAG = "ChefAiModelConfig"
    private val VALID_MODEL_NAME = Regex("^gemini-[a-z0-9][a-z0-9.\\-]{1,60}$")

    @Volatile
    private var remoteConfigReady = false

    /** Registra o padrão e busca o valor remoto em segundo plano (a troca vale na próxima chamada). */
    fun initialize(context: Context) {
        if (FirebaseApp.getApps(context).isEmpty()) return
        runCatching {
            val config = Firebase.remoteConfig
            config.setDefaultsAsync(mapOf(KEY_MODEL to DEFAULT_MODEL))
            config.fetchAndActivate().addOnFailureListener { Log.w(TAG, "Remote Config indisponível", it) }
            remoteConfigReady = true
        }.onFailure { Log.w(TAG, "Falha ao iniciar Remote Config", it) }
    }

    fun modelName(): String {
        if (!remoteConfigReady) return DEFAULT_MODEL
        val remote = runCatching { Firebase.remoteConfig.getString(KEY_MODEL) }.getOrNull()
        return resolve(remote)
    }

    /** Aceita só nomes no formato `gemini-...`; qualquer outra coisa volta ao padrão. */
    internal fun resolve(remoteValue: String?): String =
        remoteValue?.trim()?.takeIf { VALID_MODEL_NAME.matches(it) } ?: DEFAULT_MODEL
}
