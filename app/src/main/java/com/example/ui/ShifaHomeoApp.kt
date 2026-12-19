package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.AppLanguage
import com.example.ui.ads.AdMobBannerBar
import com.example.ui.components.ShifaDrawerContent
import com.example.ui.components.ShifaTopBar
import com.example.ui.components.localizedText
import com.example.ui.navigation.Routes
import com.example.ui.screens.DisclaimerRulesScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.FirstAidKitScreen
import com.example.ui.screens.HahnemannMmpScreen
import com.example.ui.screens.HomeMenuScreen
import com.example.ui.screens.MateriaMedicaScreen
import com.example.ui.screens.PotencyGuideScreen
import com.example.ui.screens.RemedyDetailScreen
import com.example.ui.screens.RepertoryScreen
import com.example.ui.screens.TissueSaltsScreen
import com.example.ui.theme.ShifaHomeoTheme
import kotlinx.coroutines.launch

private data class BottomNavTab(
    val route: String,
    val labelEn: String,
    val labelUrduScript: String,
    val labelRomanUrdu: String,
    val icon: ImageVector,
    val testTag: String
)

private val bottomTabs = listOf(
    BottomNavTab(Routes.HOME, "Menu", "مینو", "Menu", Icons.Rounded.Home, "bottom_nav_home"),
    BottomNavTab(Routes.HAHNEMANN_MMP, "MMP", "ہانیمن", "Hahnemann", Icons.Rounded.AutoStories, "bottom_nav_mmp"),
    BottomNavTab(Routes.MATERIA_MEDICA, "Remedies", "ادویات", "Dawaiyan", Icons.AutoMirrored.Rounded.MenuBook, "bottom_nav_remedies"),
    BottomNavTab(Routes.REPERTORY, "Symptoms", "علامات", "Alamaat", Icons.Rounded.HealthAndSafety, "bottom_nav_symptoms"),
    BottomNavTab(Routes.POTENCY_GUIDE, "Potency", "طاقت", "Taqat", Icons.Rounded.Science, "bottom_nav_potency")
)

@Composable
fun ShifaHomeoApp(
    viewModel: HomeoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val lang = uiState.language
    val isNastaliq = lang == AppLanguage.URDU_NASTALIQ
    var showSortMenu by remember { mutableStateOf(false) }

    val isDetailRoute = currentRoute == Routes.REMEDY_DETAIL
    val showBannerAd = !isDetailRoute && currentRoute != Routes.FIRST_AID && currentRoute != Routes.DISCLAIMER

    fun navigateTopLevel(route: String) {
        scope.launch { drawerState.close() }
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val topBarTitle = when (currentRoute) {
        Routes.HOME -> localizedText(lang, "Shifa Homeopathy Guide", "شفا ہومیوپیتھی گائیڈ", "Shifa Homeopathy Guide")
        Routes.HAHNEMANN_MMP -> localizedText(lang, "Materia Medica Pura", "ہانیمن میٹیریا میڈیکا", "Hahnemann MMP")
        Routes.MATERIA_MEDICA -> localizedText(lang, "All Remedies", "تمام ادویات", "Tamam Dawaiyan")
        Routes.REPERTORY -> localizedText(lang, "Symptom Repertory", "علامات مینو", "Alamaat Menu")
        Routes.POTENCY_GUIDE -> localizedText(lang, "Potency & Dosage", "طاقت اور خوراک", "Taqat aur Khurak")
        Routes.FIRST_AID -> localizedText(lang, "First Aid Home Kit", "فرسٹ ایڈ کٹ", "First Aid Kit")
        Routes.TISSUE_SALTS -> localizedText(lang, "Biochemic Tissue Salts", "12 ٹشو سالٹس", "12 Tissue Salts")
        Routes.FAVORITES -> localizedText(lang, "Saved Remedies", "محفوظ ادویات", "Mahfooz Dawaiyan")
        Routes.DISCLAIMER -> localizedText(lang, "Rules & Disclaimer", "اصول اور ہدایات", "Usool aur Hidayat")
        else -> localizedText(lang, "Shifa Homeopathy Guide", "شفا ہومیوپیتھی گائیڈ", "Shifa Homeopathy Guide")
    }

    ShifaHomeoTheme(
        palette = uiState.themePalette,
        useUrduNastaliq = isNastaliq,
        textZoomScale = uiState.textZoomScale
    ) {
        CompositionLocalProvider(
            LocalLayoutDirection provides if (isNastaliq) LayoutDirection.Rtl else LayoutDirection.Ltr
        ) {
            ModalNavigationDrawer(
                drawerState = drawerState,
                gesturesEnabled = !isDetailRoute,
                drawerContent = {
                    ShifaDrawerContent(
                        currentRoute = currentRoute,
                        language = lang,
                        themePalette = uiState.themePalette,
                        textZoomScale = uiState.textZoomScale,
                        favoriteCount = uiState.favoriteIds.size,
                        onSelectRoute = { route -> navigateTopLevel(route) },
                        onSelectLanguage = { viewModel.setLanguage(it) },
                        onSelectThemePalette = { viewModel.setThemePalette(it) },
                        onSetTextZoomScale = { viewModel.setTextZoomScale(it) },
                        onZoomIn = { viewModel.zoomInText() },
                        onZoomOut = { viewModel.zoomOutText() },
                        onResetZoom = { viewModel.resetTextZoom() }
                    )
                }
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val useNavigationRail = maxWidth >= 680.dp

                    Scaffold(
                        contentWindowInsets = if (isDetailRoute) WindowInsets(0, 0, 0, 0) else ScaffoldDefaults.contentWindowInsets,
                        topBar = {
                            if (!isDetailRoute) {
                                ShifaTopBar(
                                    title = topBarTitle,
                                    language = lang,
                                    onOpenMenu = { scope.launch { drawerState.open() } },
                                    onToggleLanguage = { viewModel.cycleLanguage() },
                                    actions = {
                                        if (currentRoute == Routes.MATERIA_MEDICA) {
                                            IconButton(
                                                onClick = { showSortMenu = true },
                                                modifier = Modifier
                                                    .minimumInteractiveComponentSize()
                                                    .testTag("sort_menu_button")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Rounded.Sort,
                                                    contentDescription = "Sort remedies menu"
                                                )
                                            }
                                            DropdownMenu(
                                                expanded = showSortMenu,
                                                onDismissRequest = { showSortMenu = false }
                                            ) {
                                                RemedySortOrder.entries.forEach { order ->
                                                    DropdownMenuItem(
                                                        text = {
                                                            Text(
                                                                localizedText(
                                                                    lang,
                                                                    order.labelEn,
                                                                    order.labelUrduScript,
                                                                    order.labelUrdu
                                                                )
                                                            )
                                                        },
                                                        trailingIcon = if (uiState.sortOrder == order) {
                                                            {
                                                                Icon(
                                                                    imageVector = Icons.Rounded.Check,
                                                                    contentDescription = null,
                                                                    tint = MaterialTheme.colorScheme.primary
                                                                )
                                                            }
                                                        } else null,
                                                        onClick = {
                                                            viewModel.setSortOrder(order)
                                                            showSortMenu = false
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                )
                            }
                        },
                        bottomBar = {
                            if (!isDetailRoute) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    if (showBannerAd) {
                                        AdMobBannerBar()
                                    }
                                    if (!useNavigationRail) {
                                        NavigationBar(
                                            containerColor = MaterialTheme.colorScheme.surface
                                        ) {
                                            bottomTabs.forEach { tab ->
                                                val selected = currentRoute == tab.route
                                                NavigationBarItem(
                                                    selected = selected,
                                                    onClick = { navigateTopLevel(tab.route) },
                                                    icon = {
                                                        Icon(
                                                            imageVector = tab.icon,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = {
                                                        Text(
                                                            text = localizedText(
                                                                lang,
                                                                tab.labelEn,
                                                                tab.labelUrduScript,
                                                                tab.labelRomanUrdu
                                                            ),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            maxLines = 1,
                                                            overflow = TextOverflow.Ellipsis
                                                        )
                                                    },
                                                    modifier = Modifier.testTag(tab.testTag)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            if (!isDetailRoute && useNavigationRail) {
                                NavigationRail(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ) {
                                    bottomTabs.forEach { tab ->
                                        val selected = currentRoute == tab.route
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { navigateTopLevel(tab.route) },
                                            icon = {
                                                Icon(
                                                    imageVector = tab.icon,
                                                    contentDescription = null
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = localizedText(
                                                        lang,
                                                        tab.labelEn,
                                                        tab.labelUrduScript,
                                                        tab.labelRomanUrdu
                                                    ),
                                                    maxLines = 1
                                                )
                                            },
                                            modifier = Modifier.testTag(tab.testTag)
                                        )
                                    }
                                }
                            }

                            NavHost(
                                navController = navController,
                                startDestination = Routes.HOME,
                                modifier = Modifier.weight(1f)
                            ) {
                                composable(Routes.HOME) {
                                    HomeMenuScreen(
                                        uiState = uiState,
                                        onSearchChange = { viewModel.updateSearchQuery(it) },
                                        onNavigateRoute = { route -> navigateTopLevel(route) },
                                        onOpenSystemRepertory = { sys ->
                                            viewModel.selectSystem(sys)
                                            navigateTopLevel(Routes.REPERTORY)
                                        },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.HAHNEMANN_MMP) {
                                    HahnemannMmpScreen(
                                        uiState = uiState,
                                        onSearchChange = { viewModel.updateSearchQuery(it) },
                                        onSelectVolume = { viewModel.selectMmpVolume(it) },
                                        onToggleFavorite = { viewModel.toggleFavorite(it) },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.MATERIA_MEDICA) {
                                    MateriaMedicaScreen(
                                        uiState = uiState,
                                        onSearchChange = { viewModel.updateSearchQuery(it) },
                                        onSelectOrigin = { viewModel.selectOrigin(it) },
                                        onSelectSource = { viewModel.selectSource(it) },
                                        onToggleMmpOnly = { viewModel.setMmpOnly(it) },
                                        onToggleFavorite = { viewModel.toggleFavorite(it) },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.REPERTORY) {
                                    RepertoryScreen(
                                        uiState = uiState,
                                        onSearchChange = { viewModel.updateSearchQuery(it) },
                                        onSelectSystem = { viewModel.selectSystem(it) },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.POTENCY_GUIDE) {
                                    PotencyGuideScreen(uiState = uiState)
                                }
                                composable(Routes.FIRST_AID) {
                                    FirstAidKitScreen(
                                        uiState = uiState,
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.TISSUE_SALTS) {
                                    TissueSaltsScreen(
                                        uiState = uiState,
                                        onToggleFavorite = { viewModel.toggleFavorite(it) },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.FAVORITES) {
                                    FavoritesScreen(
                                        uiState = uiState,
                                        onToggleFavorite = { viewModel.toggleFavorite(it) },
                                        onOpenRemedy = { id ->
                                            navController.navigate(Routes.remedyDetail(id))
                                        }
                                    )
                                }
                                composable(Routes.DISCLAIMER) {
                                    DisclaimerRulesScreen(uiState = uiState)
                                }
                                composable(
                                    route = Routes.REMEDY_DETAIL,
                                    arguments = listOf(navArgument("remedyId") { type = NavType.StringType })
                                ) { entry ->
                                    val remedyId = entry.arguments?.getString("remedyId") ?: ""
                                    RemedyDetailScreen(
                                        remedyId = remedyId,
                                        language = lang,
                                        textZoomScale = uiState.textZoomScale,
                                        isFavorite = remedyId in uiState.favoriteIds,
                                        onBack = { navController.popBackStack() },
                                        onToggleLanguage = { viewModel.cycleLanguage() },
                                        onZoomIn = { viewModel.zoomInText() },
                                        onZoomOut = { viewModel.zoomOutText() },
                                        onResetZoom = { viewModel.resetTextZoom() },
                                        onSetZoomScale = { viewModel.setTextZoomScale(it) },
                                        onToggleFavorite = { viewModel.toggleFavorite(remedyId) },
                                        onRecordViewed = { viewModel.recordRemedyViewed(it) },
                                        onOpenRelatedRemedy = { relatedId ->
                                            navController.navigate(Routes.remedyDetail(relatedId))
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
