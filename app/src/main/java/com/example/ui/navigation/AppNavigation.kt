package com.example.ui.navigation

import android.content.Intent
import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

/** As 6 abas da navegação principal (barra inferior no celular / trilho lateral no tablet). */
enum class AppTab(@param:StringRes val labelRes: Int, val icon: ImageVector, val testTag: String) {
    COURSE(R.string.nav_course, Icons.Default.CalendarMonth, "nav_tab_course"),
    ATLAS(R.string.nav_atlas, Icons.AutoMirrored.Filled.MenuBook, "nav_tab_atlas"),
    RECIPES(R.string.nav_recipes, Icons.Default.RestaurantMenu, "nav_tab_recipes"),
    SHOPPING(R.string.nav_shopping, Icons.Default.ShoppingCart, "nav_tab_shopping"),
    GESTION(R.string.nav_gestion, Icons.Default.Calculate, "nav_tab_gestion"),
    COMMUNITY(R.string.nav_community, Icons.Default.Groups, "nav_tab_community")
}

/** Rotas tipadas exibidas pelo NavDisplay (Navigation 3). */
sealed interface AppRoute {
    val tab: AppTab
}

data object CourseRoute : AppRoute { override val tab = AppTab.COURSE }
data object AtlasRoute : AppRoute { override val tab = AppTab.ATLAS }
data object RecipesRoute : AppRoute { override val tab = AppTab.RECIPES }
data object ShoppingRoute : AppRoute { override val tab = AppTab.SHOPPING }
data object CommunityRoute : AppRoute { override val tab = AppTab.COMMUNITY }

/** Gestão & Calculadoras; [subTab] abre direto numa sub-aba (1 = Autoavaliação & Cópia). */
data class GestionRoute(val subTab: Int = 0) : AppRoute {
    override val tab = AppTab.GESTION

    companion object {
        const val SELF_EVALUATION_SUBTAB = 1
    }
}

fun AppTab.defaultRoute(): AppRoute = when (this) {
    AppTab.COURSE -> CourseRoute
    AppTab.ATLAS -> AtlasRoute
    AppTab.RECIPES -> RecipesRoute
    AppTab.SHOPPING -> ShoppingRoute
    AppTab.GESTION -> GestionRoute()
    AppTab.COMMUNITY -> CommunityRoute
}

/**
 * Pilha de navegação no padrão Material para barra inferior: o Painel do Curso é sempre a base;
 * trocar de aba substitui a aba atual, e Voltar de qualquer aba retorna ao Painel (de onde o
 * app fecha). Salva em [rememberAppBackStack] para sobreviver a rotação e morte do processo.
 */
class AppBackStack(initial: List<AppRoute>) {

    val entries = mutableStateListOf<AppRoute>().apply {
        addAll(initial.ifEmpty { listOf(CourseRoute) })
        if (first() != CourseRoute) add(0, CourseRoute)
    }

    val currentTab: AppTab get() = entries.last().tab

    fun navigateTo(route: AppRoute) {
        if (entries.last() == route) return
        while (entries.size > 1) entries.removeAt(entries.lastIndex)
        if (route != CourseRoute) entries.add(route)
    }

    /** Retorna false quando já está no Painel (o sistema então fecha o app). */
    fun pop(): Boolean {
        if (entries.size <= 1) return false
        entries.removeAt(entries.lastIndex)
        return true
    }

    companion object {
        private fun AppRoute.serialize(): String =
            if (this is GestionRoute) "${tab.name}:$subTab" else tab.name

        private fun deserialize(value: String): AppRoute? {
            val tab = runCatching { AppTab.valueOf(value.substringBefore(':')) }.getOrNull() ?: return null
            return if (tab == AppTab.GESTION) {
                GestionRoute(value.substringAfter(':', "0").toIntOrNull() ?: 0)
            } else {
                tab.defaultRoute()
            }
        }

        val Saver: Saver<AppBackStack, ArrayList<String>> = Saver(
            save = { stack -> ArrayList(stack.entries.map { it.serialize() }) },
            restore = { saved -> AppBackStack(saved.mapNotNull(::deserialize)) }
        )
    }
}

@Composable
fun rememberAppBackStack(): AppBackStack = rememberSaveable(saver = AppBackStack.Saver) {
    AppBackStack(listOf(CourseRoute))
}

/** Deep links internos (ex.: notificação de cronômetro abre direto a aba Receitas). */
object AppDeepLinks {
    const val EXTRA_OPEN_TAB = "com.example.extra.OPEN_TAB"

    fun routeFrom(intent: Intent?): AppRoute? {
        val tabName = intent?.getStringExtra(EXTRA_OPEN_TAB) ?: return null
        return runCatching { AppTab.valueOf(tabName) }.getOrNull()?.defaultRoute()
    }
}
