package uk.ac.tees.mad.sxxxxxxxx.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import uk.ac.tees.mad.sxxxxxxxx.ui.about.AboutScreen
import uk.ac.tees.mad.sxxxxxxxx.ui.areadetail.AreaDetailScreen
import uk.ac.tees.mad.sxxxxxxxx.ui.home.HomeScreen
import uk.ac.tees.mad.sxxxxxxxx.ui.saved.SavedPlacesScreen
import uk.ac.tees.mad.sxxxxxxxx.ui.splash.SplashScreen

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
                onOpenArea = { nav.navigate(NavRoutes.AREA_DETAIL) },
                onOpenAbout = { nav.navigate(NavRoutes.ABOUT) },
                onOpenSaved = { nav.navigate(NavRoutes.SAVED) }
            )
        }

        composable(NavRoutes.AREA_DETAIL) {
            AreaDetailScreen(onBack = { nav.popBackStack() })
        }

        composable(NavRoutes.ABOUT) {
            AboutScreen(onBack = { nav.popBackStack() })
        }

        composable(NavRoutes.SAVED) {
            SavedPlacesScreen(onBack = { nav.popBackStack() })
        }
    }
}
