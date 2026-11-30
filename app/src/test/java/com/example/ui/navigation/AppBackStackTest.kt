package com.example.ui.navigation

import android.content.Intent
import androidx.compose.runtime.saveable.SaverScope
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AppBackStackTest {

    @Test
    fun courseIsAlwaysTheBase_andSwitchingTabsReplacesTheTop() {
        val stack = AppBackStack(listOf(CourseRoute))
        stack.navigateTo(RecipesRoute)
        stack.navigateTo(ShoppingRoute)
        assertEquals(listOf(CourseRoute, ShoppingRoute), stack.entries.toList())
        assertEquals(AppTab.SHOPPING, stack.currentTab)

        stack.navigateTo(CourseRoute)
        assertEquals(listOf<AppRoute>(CourseRoute), stack.entries.toList())
    }

    @Test
    fun backReturnsToCourse_thenLetsTheSystemCloseTheApp() {
        val stack = AppBackStack(listOf(CourseRoute))
        stack.navigateTo(GestionRoute(GestionRoute.SELF_EVALUATION_SUBTAB))
        assertTrue(stack.pop())
        assertEquals(AppTab.COURSE, stack.currentTab)
        assertFalse("no Painel o Voltar fecha o app", stack.pop())
    }

    @Test
    fun saver_restoresRoutesIncludingGestionSubTab() {
        val stack = AppBackStack(listOf(CourseRoute))
        stack.navigateTo(GestionRoute(1))
        val scope = SaverScope { true }
        val saved = with(AppBackStack.Saver) { scope.save(stack) }!!
        val restored = AppBackStack.Saver.restore(saved)!!
        assertEquals(listOf(CourseRoute, GestionRoute(1)), restored.entries.toList())
    }

    @Test
    fun restoredStackWithoutCourse_getsCourseAsBase() {
        assertEquals(listOf(CourseRoute, AtlasRoute), AppBackStack(listOf(AtlasRoute)).entries.toList())
        assertEquals(listOf<AppRoute>(CourseRoute), AppBackStack(emptyList()).entries.toList())
    }

    @Test
    fun deepLink_parsesKnownTabsOnly() {
        assertEquals(RecipesRoute, AppDeepLinks.routeFrom(Intent().putExtra(AppDeepLinks.EXTRA_OPEN_TAB, "RECIPES")))
        assertNull(AppDeepLinks.routeFrom(Intent().putExtra(AppDeepLinks.EXTRA_OPEN_TAB, "NAO_EXISTE")))
        assertNull(AppDeepLinks.routeFrom(Intent()))
        assertNull(AppDeepLinks.routeFrom(null))
    }
}
