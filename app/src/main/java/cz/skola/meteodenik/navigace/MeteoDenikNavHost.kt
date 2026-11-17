package cz.skola.meteodenik.navigace

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import cz.skola.meteodenik.gui.DetailObrazovka
import cz.skola.meteodenik.gui.MestaObrazovka

@Composable
fun MeteoDenikNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Seznam, modifier = modifier) {
        composable<Seznam> {
            MestaObrazovka(onVybratMesto = {id -> navController.navigate(Detail(id)) {launchSingleTop = true} })
        }
        composable<Detail> {
            DetailObrazovka(onZpet = { navController.popBackStack()})
        }
    }
}