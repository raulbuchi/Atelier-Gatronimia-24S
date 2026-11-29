package com.example.core.media

import android.content.Context
import android.net.Uri
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Fotos da câmera gravadas em `filesDir/mep_creations` (expostas via FileProvider).
 * Remove a foto antiga ao trocar/excluir uma ficha e varre arquivos órfãos, para o
 * armazenamento do app não crescer indefinidamente.
 */
class MepPhotoStore(context: Context) {

    private val appContext = context.applicationContext
    private val directory = File(appContext.filesDir, DIR_NAME)
    private val authority = "${appContext.packageName}.fileprovider"

    /** Arquivo correspondente a uma URI de foto do próprio app, ou null (galeria, nuvem, inválida). */
    fun ownedFile(uriString: String?): File? {
        if (uriString.isNullOrBlank()) return null
        val uri = runCatching { Uri.parse(uriString) }.getOrNull() ?: return null
        if (uri.scheme != "content" || uri.authority != authority) return null
        val segments = uri.pathSegments
        if (segments.size != 2 || segments[0] != DIR_NAME) return null
        val candidate = File(directory, segments[1])
        val insideDir = runCatching {
            candidate.canonicalFile.parentFile == directory.canonicalFile
        }.getOrDefault(false)
        return candidate.takeIf { insideDir }
    }

    suspend fun delete(uriString: String?): Boolean = withContext(Dispatchers.IO) {
        ownedFile(uriString)?.takeIf { it.exists() }?.delete() ?: false
    }

    /**
     * Apaga fotos não referenciadas por nenhuma ficha e com mais de [minAgeMs] (protege uma foto
     * recém-capturada que ainda será vinculada a uma ficha ou a um post). Retorna quantas apagou.
     */
    suspend fun sweepOrphans(
        referencedUris: Collection<String>,
        nowMs: Long = System.currentTimeMillis(),
        minAgeMs: Long = ORPHAN_MIN_AGE_MS
    ): Int = withContext(Dispatchers.IO) {
        val referenced = referencedUris.mapNotNull { ownedFile(it)?.name }.toSet()
        directory.listFiles().orEmpty()
            .filter { it.isFile && it.name !in referenced && nowMs - it.lastModified() > minAgeMs }
            .count { it.delete() }
    }

    companion object {
        const val DIR_NAME = "mep_creations"
        const val ORPHAN_MIN_AGE_MS = 24L * 60 * 60 * 1000
    }
}
