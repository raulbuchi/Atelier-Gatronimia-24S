package com.example.ui.components

import android.graphics.Bitmap
import android.util.LruCache
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.produceState
import com.example.core.media.MediaCompressor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Miniaturas Base64 (posts, avatares, fichas) decodificadas fora da main thread, com um cache
 * limitado em bytes para não decodificar de novo a cada recomposição nem estourar a memória.
 */
object Base64BitmapCache {
    private const val MAX_BYTES = 16 * 1024 * 1024 // 16 MB de miniaturas decodificadas

    private val cache = object : LruCache<String, Bitmap>(MAX_BYTES) {
        override fun sizeOf(key: String, value: Bitmap): Int = value.byteCount
    }

    private fun keyOf(base64: String) = "${base64.length}:${base64.hashCode()}"

    fun peek(base64: String): Bitmap? = cache.get(keyOf(base64))

    /** Decodifica (em Dispatchers.Default) e guarda no cache; retorna null se o Base64 for inválido. */
    suspend fun decode(base64: String): Bitmap? {
        peek(base64)?.let { return it }
        val bitmap = withContext(Dispatchers.Default) { MediaCompressor.decodeBase64ToBitmap(base64) }
        if (bitmap != null) cache.put(keyOf(base64), bitmap)
        return bitmap
    }
}

/** Bitmap de um Base64 decodificado em segundo plano; null enquanto carrega ou se for vazio/inválido. */
@Composable
fun rememberBase64Bitmap(base64: String?): State<Bitmap?> =
    produceState(initialValue = base64?.takeIf { it.isNotBlank() }?.let { Base64BitmapCache.peek(it) }, base64) {
        value = base64?.takeIf { it.isNotBlank() }?.let { Base64BitmapCache.decode(it) }
    }
