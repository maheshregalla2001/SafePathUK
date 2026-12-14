package uk.ac.tees.mad.s3654526.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import uk.ac.tees.mad.s3654526.ui.about.AboutScreen
import uk.ac.tees.mad.s3654526.ui.areadetail.AreaDetailScreen
import uk.ac.tees.mad.s3654526.ui.home.HomeScreen
import uk.ac.tees.mad.s3654526.ui.saved.SavedPlacesScreen
import uk.ac.tees.mad.s3654526.ui.splash.SplashScreen

@Composable
fun SafePathNavHost(nav: NavHostController) {
    NavHost(navController = nav, startDestination = NavRoutes.SPLASH) {

        composable(NavRoutes.SPLASH) {
            SplashScreen(onDone = {
                nav.navigate(NavRoutes.HOME) {
                    popUpTo(NavRoutes.SPLASH) { inclusive = true }
                }
            })
        }

        composable(NavRoutes.HOME) {
            HomeScreen(
                onOpenArea = { nav.navigate(NavRoutes.area()) },
                onOpenAbout = { nav.navigate(NavRoutes.ABOUT) },
                onOpenSaved = { nav.navigate(NavRoutes.SAVED) }
            )
        }

        composable(
            route = NavRoutes.AREA_DETAIL,
            arguments = listOf(navArgument("placeId") { type = NavType.LongType; defaultValue = 0L })
        ) { entry ->
            AreaDetailScreen(
                placeId = entry.arguments?.getLong("placeId") ?: 0L,
                onBack = { nav.popBackStack() }
            )
        }

        composable(NavRoutes.ABOUT) {
            AboutScreen(onBack = { nav.popBackStack() })
        }

        composable(NavRoutes.SAVED) {
            SavedPlacesScreen(
                onBack = { nav.popBackStack() },
                onOpenPlace = { nav.navigate(NavRoutes.area(it)) }
            )
        }
    }
}
