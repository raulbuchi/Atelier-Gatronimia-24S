package com.example.ui

import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.example.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Testes de interface do app inteiro (MainActivity real, sem emulador). Pegam a classe de bug
 * "o app fecha ao abrir" e cobrem o Painel, a navegação, o Modo Cozinha e a restauração de estado.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MainActivityUiTest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    private fun AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>.awaitTag(
        tag: String,
        timeoutMs: Long = 15_000
    ) = waitUntil(timeoutMs) { onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }

    private fun pressBack() {
        compose.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        compose.waitForIdle()
    }

    @Test
    fun launch_loadsContentAndShowsDashboardWithNavigation() {
        compose.awaitTag("course_progress_card")

        listOf("course", "atlas", "recipes", "shopping", "gestion", "community").forEach {
            compose.onNodeWithTag("nav_tab_$it").assertExists()
        }
        compose.onNodeWithTag("nav_tab_course").assertIsSelected()
        // Semana nova: nenhum critério cumprido, então não dá para concluir.
        compose.onNodeWithTag("course_complete_week").assertIsNotEnabled()
    }

    @Test
    fun kitchenMode_enterThenBackExitsModeBeforeLeavingTab() {
        compose.awaitTag("course_progress_card")
        compose.onNodeWithTag("nav_tab_recipes").performClick()
        compose.awaitTag("enter_kitchen_mode_button")

        compose.onNodeWithTag("enter_kitchen_mode_button").performScrollTo().performClick()
        compose.awaitTag("exit_kitchen_mode_button")
        compose.onNodeWithTag("next_cooking_step_button").assertExists()

        // 1º Voltar: sai do Modo Cozinha mas continua na aba Receitas.
        pressBack()
        compose.awaitTag("enter_kitchen_mode_button")
        compose.onNodeWithTag("nav_tab_recipes").assertIsSelected()

        // 2º Voltar: retorna ao Painel.
        pressBack()
        compose.awaitTag("course_progress_card")
        compose.onNodeWithTag("nav_tab_course").assertIsSelected()
    }

    @Test
    fun selfEvaluationShortcut_opensSelfEvaluationSubTab() {
        compose.awaitTag("criterion_self_eval")
        compose.onNodeWithTag("criterion_self_eval").performScrollTo()
        compose.onAllNodesWithText("Avaliar")[0].performClick()

        compose.awaitTag("gestion_subtab_1")
        compose.onNodeWithTag("gestion_subtab_1").assertIsSelected()
        compose.onNodeWithTag("nav_tab_gestion").assertIsSelected()
    }

    @Test
    fun selectedTab_survivesActivityRecreation() {
        compose.awaitTag("course_progress_card")
        compose.onNodeWithTag("nav_tab_shopping").performClick()
        compose.onNodeWithTag("nav_tab_shopping").assertIsSelected()

        compose.activityRule.scenario.recreate()

        compose.awaitTag("nav_tab_shopping")
        compose.onNodeWithTag("nav_tab_shopping").assertIsSelected()
    }

    @Test
    @Config(fontScale = 2.0f)
    fun largeFont_mainFlowsStayUsable() {
        compose.awaitTag("course_progress_card")
        compose.onNodeWithTag("course_complete_week").assertExists()
        compose.onNodeWithTag("nav_tab_recipes").performClick()
        compose.awaitTag("enter_kitchen_mode_button")
        compose.onNodeWithTag("enter_kitchen_mode_button").performScrollTo().performClick()
        compose.awaitTag("exit_kitchen_mode_button")
    }

    @Test
    fun studyTimer_startsFromDashboard() {
        compose.awaitTag("start_study_block_button")
        compose.onNodeWithTag("start_study_block_button").performScrollTo().performClick()

        compose.waitUntil(10_000) { compose.onAllNodesWithText("Pausar Bloco").fetchSemanticsNodes().isNotEmpty() }
    }
}
