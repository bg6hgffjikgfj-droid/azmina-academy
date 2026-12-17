package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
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
import com.example.ui.navigation.AcademyRoutes
import com.example.ui.screens.AboutAcademyScreen
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.CompareTensesScreen
import com.example.ui.screens.DailyChallengeScreen
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuickRevisionScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.QuizzesHubScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TensesPathScreen
import com.example.ui.theme.EnglishTensesAcademyTheme
import com.example.ui.viewmodel.AcademyViewModel
import com.example.util.TtsSpeaker

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AcademyViewModel = viewModel()
            val preferences by viewModel.preferences.collectAsStateWithLifecycle()
            val useDarkTheme = if (preferences.followSystemTheme) {
                isSystemInDarkTheme()
            } else {
                preferences.darkModeEnabled
            }

            EnglishTensesAcademyTheme(darkTheme = useDarkTheme) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    EnglishTensesAcademyApp(viewModel = viewModel)
                }
            }
        }
    }
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun EnglishTensesAcademyApp(viewModel: AcademyViewModel) {
    val navController = rememberNavController()
    val dashboard by viewModel.dashboardState.collectAsStateWithLifecycle()
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val dailyHistory by viewModel.dailyHistory.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val ttsSpeaker = remember(context) { TtsSpeaker(context) }

    LaunchedEffect(preferences.ttsSpeechRate) {
        ttsSpeaker.setRate(preferences.ttsSpeechRate)
    }

    DisposableEffect(ttsSpeaker) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val topLevelItems = listOf(
        BottomNavItem(
            route = AcademyRoutes.HOME,
            label = "الرئيسية",
            selectedIcon = Icons.Rounded.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_home"
        ),
        BottomNavItem(
            route = AcademyRoutes.TENSES,
            label = "الأزمنة",
            selectedIcon = Icons.AutoMirrored.Rounded.MenuBook,
            unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
            testTag = "nav_tenses"
        ),
        BottomNavItem(
            route = AcademyRoutes.QUIZZES,
            label = "الاختبارات",
            selectedIcon = Icons.Rounded.Quiz,
            unselectedIcon = Icons.Outlined.Quiz,
            testTag = "nav_quizzes"
        ),
        BottomNavItem(
            route = AcademyRoutes.PROGRESS,
            label = "تقدمي",
            selectedIcon = Icons.Rounded.AutoGraph,
            unselectedIcon = Icons.Outlined.AutoGraph,
            testTag = "nav_progress"
        )
    )

    val showBottomBar = currentRoute in topLevelItems.map { it.route }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    topLevelItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(text = item.label) },
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        val effectiveAdPromptsToday = remember(preferences.adDateKey, preferences.adPromptsShownToday, viewModel.todayDateKey) {
            if (preferences.adDateKey == viewModel.todayDateKey) preferences.adPromptsShownToday else 0
        }

        NavHost(
            navController = navController,
            startDestination = AcademyRoutes.HOME,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(AcademyRoutes.HOME) {
                HomeScreen(
                    dashboard = dashboard,
                    nextRecommendedLessonId = viewModel.getNextRecommendedLessonId(),
                    onStartLearning = { lessonId ->
                        navController.navigate(AcademyRoutes.lessonRoute(lessonId))
                    },
                    onOpenTenses = {
                        navController.navigate(AcademyRoutes.TENSES) {
                            launchSingleTop = true
                        }
                    },
                    onOpenQuizzes = {
                        navController.navigate(AcademyRoutes.QUIZZES) {
                            launchSingleTop = true
                        }
                    },
                    onOpenDailyChallenge = {
                        navController.navigate(AcademyRoutes.DAILY_CHALLENGE)
                    },
                    onOpenDictionary = {
                        navController.navigate(AcademyRoutes.DICTIONARY)
                    },
                    onOpenCompare = {
                        navController.navigate(AcademyRoutes.COMPARE)
                    },
                    onOpenAchievements = {
                        navController.navigate(AcademyRoutes.ACHIEVEMENTS)
                    },
                    onOpenProgress = {
                        navController.navigate(AcademyRoutes.PROGRESS) {
                            launchSingleTop = true
                        }
                    },
                    onOpenSettings = {
                        navController.navigate(AcademyRoutes.SETTINGS)
                    },
                    onOpenAbout = {
                        navController.navigate(AcademyRoutes.ABOUT)
                    },
                    onOpenPrivacy = {
                        navController.navigate(AcademyRoutes.PRIVACY)
                    },
                    onSpinWheel = { xp, label ->
                        viewModel.spinDailyWheel(xp, label)
                    },
                    onOpenChest = { milestone ->
                        viewModel.openRewardChest(milestone)
                    },
                    adPromptsShownToday = effectiveAdPromptsToday,
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    onRecordAdPromptShown = { viewModel.recordAdPromptShown() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    contentPadding = innerPadding
                )
            }

            composable(AcademyRoutes.TENSES) {
                TensesPathScreen(
                    lessonProgressMap = dashboard.lessonProgressMap,
                    onSelectLesson = { id ->
                        navController.navigate(AcademyRoutes.lessonRoute(id))
                    },
                    onBack = null,
                    bottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding())
                )
            }

            composable(AcademyRoutes.QUIZZES) {
                QuizzesHubScreen(
                    dashboard = dashboard,
                    onStartQuiz = { quizType, param, speedMode ->
                        navController.navigate(AcademyRoutes.quizRoute(quizType, param, speedMode))
                    },
                    onOpenQuickRevision = {
                        navController.navigate(AcademyRoutes.QUICK_REVISION)
                    },
                    onBack = null,
                    bottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding())
                )
            }

            composable(AcademyRoutes.PROGRESS) {
                ProgressScreen(
                    dashboard = dashboard,
                    preferences = preferences,
                    onUpdateStudentName = { viewModel.updateStudentName(it) },
                    onSetThemeMode = { follow, dark -> viewModel.setThemeMode(follow, dark) },
                    onSetTtsRate = { viewModel.setTtsSpeechRate(it) },
                    onReviewWrongQuestions = {
                        navController.navigate(AcademyRoutes.quizRoute("WRONG_REVIEW", "wrong", false))
                    },
                    onOpenLesson = { id ->
                        navController.navigate(AcademyRoutes.lessonRoute(id))
                    },
                    onOpenSettings = {
                        navController.navigate(AcademyRoutes.SETTINGS)
                    },
                    onResetProgress = { viewModel.resetAllProgress() },
                    onBack = null,
                    bottomPadding = PaddingValues(bottom = innerPadding.calculateBottomPadding())
                )
            }

            composable(AcademyRoutes.SETTINGS) {
                SettingsScreen(
                    studentName = dashboard.stats.studentName,
                    preferences = preferences,
                    onUpdateStudentName = { viewModel.updateStudentName(it) },
                    onSetThemeMode = { follow, dark -> viewModel.setThemeMode(follow, dark) },
                    onSetTtsRate = { viewModel.setTtsSpeechRate(it) },
                    onExportBackupJson = { viewModel.exportBackupJson() },
                    onImportBackupJson = { json -> viewModel.importBackupJson(json) },
                    onResetProgress = { viewModel.resetAllProgress() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onOpenAbout = { navController.navigate(AcademyRoutes.ABOUT) },
                    onOpenPrivacy = { navController.navigate(AcademyRoutes.PRIVACY) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.ABOUT) {
                AboutAcademyScreen(
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onOpenPrivacy = { navController.navigate(AcademyRoutes.PRIVACY) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.PRIVACY) {
                PrivacyPolicyScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.QUICK_REVISION) {
                QuickRevisionScreen(
                    onOpenLesson = { lessonId ->
                        navController.navigate(AcademyRoutes.lessonRoute(lessonId))
                    },
                    onStartLessonQuiz = { lessonId ->
                        navController.navigate(AcademyRoutes.quizRoute("LESSON", lessonId.toString(), false))
                    },
                    onSpeak = { ttsSpeaker.speak(it) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.DAILY_CHALLENGE) {
                DailyChallengeScreen(
                    todayDateKey = viewModel.todayDateKey,
                    todayChallenge = dashboard.todayChallenge,
                    currentStreak = dashboard.stats.currentStreak,
                    bestStreak = dashboard.stats.bestStreak,
                    history = dailyHistory,
                    onStartDailyQuiz = {
                        navController.navigate(
                            AcademyRoutes.quizRoute("DAILY_CHALLENGE", viewModel.todayDateKey, false)
                        )
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.DICTIONARY) {
                DictionaryScreen(
                    onOpenLesson = { lessonId ->
                        navController.navigate(AcademyRoutes.lessonRoute(lessonId))
                    },
                    onSpeak = { ttsSpeaker.speak(it) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.COMPARE) {
                CompareTensesScreen(
                    onOpenLesson = { lessonId ->
                        navController.navigate(AcademyRoutes.lessonRoute(lessonId))
                    },
                    onSpeak = { ttsSpeaker.speak(it) },
                    adPromptsShownToday = effectiveAdPromptsToday,
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    onRecordAdPromptShown = { viewModel.recordAdPromptShown() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(AcademyRoutes.ACHIEVEMENTS) {
                AchievementsScreen(
                    dashboard = dashboard,
                    onSpinWheel = { xp, label -> viewModel.spinDailyWheel(xp, label) },
                    onOpenChest = { milestone -> viewModel.openRewardChest(milestone) },
                    adPromptsShownToday = effectiveAdPromptsToday,
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    onRecordAdPromptShown = { viewModel.recordAdPromptShown() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = AcademyRoutes.LESSON,
                arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
            ) { backStackEntry ->
                val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 1
                LessonDetailScreen(
                    lessonId = lessonId,
                    progress = dashboard.lessonProgressMap[lessonId],
                    onMarkSectionVisited = { id, section ->
                        viewModel.markSectionVisited(id, section)
                    },
                    onStartLessonQuiz = { id ->
                        navController.navigate(AcademyRoutes.quizRoute("LESSON", id.toString(), false))
                    },
                    onOpenComparison = {
                        navController.navigate(AcademyRoutes.COMPARE)
                    },
                    onSpeak = { ttsSpeaker.speak(it) },
                    adPromptsShownToday = effectiveAdPromptsToday,
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    onRecordAdPromptShown = { viewModel.recordAdPromptShown() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = AcademyRoutes.QUIZ,
                arguments = listOf(
                    navArgument("quizType") { type = NavType.StringType },
                    navArgument("param") { type = NavType.StringType },
                    navArgument("speedMode") { type = NavType.BoolType }
                )
            ) { backStackEntry ->
                val quizType = backStackEntry.arguments?.getString("quizType") ?: "PRACTICE"
                val param = backStackEntry.arguments?.getString("param") ?: "0"
                val speedMode = backStackEntry.arguments?.getBoolean("speedMode") ?: false
                val prevBest = remember(quizType, param, dashboard.lessonProgressMap, dashboard.quizAttempts) {
                    if (quizType == "LESSON") {
                        dashboard.lessonProgressMap[param.toIntOrNull()]?.bestQuizScore ?: 0
                    } else {
                        dashboard.quizAttempts.filter { it.quizType == quizType }.maxOfOrNull { it.scorePercent } ?: 0
                    }
                }

                QuizScreen(
                    quizType = quizType,
                    param = param,
                    isSpeedMode = speedMode,
                    todayDateKey = viewModel.todayDateKey,
                    studentName = dashboard.stats.studentName,
                    currentTitleAr = dashboard.currentTitle?.titleAr,
                    adPromptsShownToday = effectiveAdPromptsToday,
                    adDateKey = preferences.adDateKey,
                    lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
                    wrongQuestionIds = dashboard.wrongQuestions.map { it.questionId },
                    previousBestScore = prevBest,
                    onSubmitResult = { title, type, lessonId, correctIds, wrongItems, orderCorrect, total, isSpeed, p ->
                        viewModel.recordQuizResult(
                            quizTitle = title,
                            quizType = type,
                            lessonId = lessonId,
                            correctQuestionIds = correctIds,
                            wrongQuestionItems = wrongItems,
                            orderWordsCorrectInSession = orderCorrect,
                            totalQuestions = total,
                            isSpeedMode = isSpeed,
                            param = p
                        )
                    },
                    onRecordAdPromptShown = { viewModel.recordAdPromptShown() },
                    onRecordAdClick = { viewModel.recordAdClick() },
                    onSpeak = { ttsSpeaker.speak(it) },
                    onOpenNextLesson = { nextId ->
                        navController.navigate(AcademyRoutes.lessonRoute(nextId)) {
                            popUpTo(AcademyRoutes.HOME) { inclusive = false }
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
