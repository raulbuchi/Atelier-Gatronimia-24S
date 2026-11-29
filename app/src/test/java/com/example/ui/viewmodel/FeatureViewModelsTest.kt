package com.example.ui.viewmodel

import android.app.Application
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.core.media.MepPhotoStore
import com.example.core.session.CourseSession
import com.example.core.session.UserMessages
import com.example.core.timers.TimerAlarmScheduler
import com.example.core.timers.TimerCoordinator
import com.example.data.curriculum.CourseContent
import com.example.data.curriculum.SwissmilkAndBaseRecipesCatalog
import com.example.data.local.AtelierDatabase
import com.example.data.local.CourseProgressEntity
import com.example.data.local.LocalKitchenRepository
import com.example.data.local.SelfEvalEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Integração entre os ViewModels por funcionalidade via sessão do curso e canal de avisos compartilhados. */
@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class FeatureViewModelsTest {

    private val app: Application = ApplicationProvider.getApplicationContext()
    private lateinit var db: AtelierDatabase
    private lateinit var repo: LocalKitchenRepository
    private val messages = UserMessages()

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        CourseContent.install(app)
        db = Room.inMemoryDatabaseBuilder(app, AtelierDatabase::class.java).allowMainThreadQueries().build()
        repo = LocalKitchenRepository(db.atelierDao())
    }

    @After
    fun tearDown() {
        db.close()
        Dispatchers.resetMain()
    }

    private fun coordinator() = TimerCoordinator(app, db.atelierDao(), TimerAlarmScheduler(app))

    /** O Room responde em threads reais; espera em tempo real (o runTest usa tempo virtual). */
    private suspend fun <T> awaitReal(block: suspend () -> T): T =
        withContext(Dispatchers.Default.limitedParallelism(1)) { withTimeout(5_000) { block() } }

    @Test
    fun session_restoresSavedFocusedWeek() = runTest {
        db.atelierDao().upsertCourseProgress(CourseProgressEntity(startEpochDay = 20_000, focusedWeekNumber = 7))
        val session = CourseSession(repo, backgroundScope)
        assertEquals(7, awaitReal { session.selectedWeek.first { it == 7 } })
    }

    @Test
    fun kitchen_followsWeekSelectedInAnotherTab_andWeekIsPersisted() = runTest {
        val session = CourseSession(repo, backgroundScope)
        val course = CourseViewModel(repo, session, coordinator(), messages)
        val kitchen = KitchenViewModel(repo, session, coordinator(), messages, MepPhotoStore(app))

        course.selectWeek(8)

        val expected = SwissmilkAndBaseRecipesCatalog.recipesForWeek(8).first().id
        assertEquals(expected, awaitReal { kitchen.selectedRecipeId.first { it == expected } })
        assertEquals(8, kitchen.selectedWeekNumber.value)
        val saved = awaitReal { repo.courseProgress.first { it?.focusedWeekNumber == 8 } }
        assertEquals(8, saved?.focusedWeekNumber)
    }

    @Test
    fun mepCriterion_requiresBlock8_soTheStarterSheetDoesNotCount() = runTest {
        val session = CourseSession(repo, backgroundScope)
        val course = CourseViewModel(repo, session, coordinator(), messages)
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { course.courseProgress.collect {} }

        val starter = com.example.data.local.MepSheetEntity(recipeId = "custom_mep_1", weekNumber = 2)
        repo.saveMepComplete(starter, emptyList())
        awaitReal { repo.mepSheets.first { it.isNotEmpty() } }
        awaitReal { course.courseProgress.first { it.week(2) != null } }
        assertFalse("ficha sem Bloco 8 não conta", course.courseProgress.value.week(2)!!.mepSheetDone)

        repo.saveMepComplete(starter.copy(block8Selbstkontrolle = "Erkenntnisse: selagem em 2 lotes."), emptyList())
        assertTrue(awaitReal { course.courseProgress.first { it.week(2)?.mepSheetDone == true } }.week(2)!!.mepSheetDone)
    }

    @Test
    fun regeneratingShopping_preservesPurchasedMarksAndDates() = runTest {
        val session = CourseSession(repo, backgroundScope)
        val pantry = PantryViewModel(repo, session, messages)
        pantry.generateShoppingForWeek(8, 1.0)
        val first = awaitReal { repo.shoppingItems.first { list -> list.any { it.weekNumber == 8 } } }
            .filter { it.weekNumber == 8 }
        val marked = first.first()
        repo.upsertShoppingItem(marked.copy(isPurchased = true, batchDate = "Lote 42", expiryDate = "05/12"))
        awaitReal { repo.shoppingItems.first { list -> list.any { it.isPurchased } } }

        pantry.generateShoppingForWeek(8, 2.0)
        val regenerated = awaitReal {
            repo.shoppingItems.first { list ->
                list.filter { it.weekNumber == 8 }.let { w -> w.size == first.size && w.any { it.netQuantityPl > marked.netQuantityPl * 1.5 } }
            }
        }.filter { it.weekNumber == 8 }
        val same = regenerated.single { it.ingredientName == marked.ingredientName && it.sector == marked.sector && it.unit == marked.unit }
        assertTrue(same.isPurchased)
        assertEquals("Lote 42", same.batchDate)
        assertEquals("05/12", same.expiryDate)
        assertEquals(marked.netQuantityPl * 2, same.netQuantityPl, 0.001)
    }

    @Test
    fun messagesFromDifferentFeatures_reachTheSharedChannel() = runTest {
        val received = mutableListOf<String>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { messages.messages.toList(received) }
        val session = CourseSession(repo, backgroundScope)
        val course = CourseViewModel(repo, session, coordinator(), messages)
        val assessment = AssessmentViewModel(repo, session, messages)

        course.completeWeek(1) // critérios não atendidos → aviso imediato
        assessment.saveSelfEvaluation(SelfEvalEntity(weekNumber = 1))
        awaitReal { repo.selfEvaluations.first { it.isNotEmpty() } }
        awaitReal { while (received.size < 2) kotlinx.coroutines.delay(10) }

        assertTrue(received[0].contains("Conclua os 4 critérios da Semana 1"))
        assertTrue(received[1].contains("Autoavaliação de Bancada da Semana 1 registrada"))
    }
}
