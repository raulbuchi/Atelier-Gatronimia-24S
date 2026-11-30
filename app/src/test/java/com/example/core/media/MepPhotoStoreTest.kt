package com.example.core.media

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import java.io.File
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MepPhotoStoreTest {

    private val app: Application = ApplicationProvider.getApplicationContext()
    private val store = MepPhotoStore(app)
    private val dir = File(app.filesDir, MepPhotoStore.DIR_NAME)
    private val now = 10_000_000_000L
    private val day = MepPhotoStore.ORPHAN_MIN_AGE_MS

    private fun uriFor(name: String) = "content://${app.packageName}.fileprovider/mep_creations/$name"

    private fun photo(name: String, ageMs: Long) = File(dir, name).apply {
        writeText("jpeg")
        setLastModified(now - ageMs)
    }

    @Before
    fun setUp() {
        dir.deleteRecursively()
        dir.mkdirs()
    }

    @Test
    fun ownedFile_acceptsOnlyAppPhotosInsideTheFolder() {
        assertEquals(File(dir, "a.jpg").canonicalPath, store.ownedFile(uriFor("a.jpg"))!!.canonicalPath)
        assertNull("galeria", store.ownedFile("content://media/external/images/media/12"))
        assertNull("outro app", store.ownedFile("content://other.app.fileprovider/mep_creations/a.jpg"))
        assertNull("path traversal", store.ownedFile(uriFor("..%2F..%2Fdatabases%2Fatelier.db")))
        assertNull(store.ownedFile(""))
        assertNull(store.ownedFile("firestore://portfolio_media/abc"))
    }

    @Test
    fun delete_removesOnlyOwnedPhoto() = runTest {
        val f = photo("x.jpg", 0)
        assertTrue(store.delete(uriFor("x.jpg")))
        assertFalse(f.exists())
        assertFalse(store.delete("content://media/external/images/media/1"))
    }

    @Test
    fun sweep_keepsReferencedAndRecentPhotos() = runTest {
        val referenced = photo("ref.jpg", 3 * day)
        val orphanOld = photo("old.jpg", 3 * day)
        val orphanRecent = photo("recent.jpg", day / 2)

        val deleted = store.sweepOrphans(listOf(uriFor("ref.jpg")), nowMs = now)

        assertEquals(1, deleted)
        assertTrue(referenced.exists())
        assertFalse(orphanOld.exists())
        assertTrue("foto recente pode estar aguardando vínculo", orphanRecent.exists())
    }
}
