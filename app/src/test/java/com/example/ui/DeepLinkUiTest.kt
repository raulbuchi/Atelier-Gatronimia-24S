package com.example.ui

import android.content.Intent
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import com.example.MainActivity
import com.example.ui.navigation.AppDeepLinks
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** A notificação de um cronômetro da cozinha abre o app direto na aba Receitas. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DeepLinkUiTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    @Test
    fun timerNotificationIntent_opensRecipesTab_andBackReturnsToCourse() {
        val intent = Intent(ApplicationProvider.getApplicationContext(), MainActivity::class.java)
            .putExtra(AppDeepLinks.EXTRA_OPEN_TAB, "RECIPES")

        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            compose.waitUntil(15_000) {
                compose.onAllNodesWithTag("enter_kitchen_mode_button").fetchSemanticsNodes().isNotEmpty()
            }
            compose.onNodeWithTag("nav_tab_recipes").assertIsSelected()

            scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
            compose.waitUntil(10_000) {
                compose.onAllNodesWithTag("course_progress_card").fetchSemanticsNodes().isNotEmpty()
            }
            compose.onNodeWithTag("nav_tab_course").assertIsSelected()
        }
    }
}
