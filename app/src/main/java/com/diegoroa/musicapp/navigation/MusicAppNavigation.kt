package com.diegoroa.musicapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.diegoroa.musicapp.data.repository.MusicRepository
import com.diegoroa.musicapp.ui.screens.DetailScreen
import com.diegoroa.musicapp.ui.screens.HomeScreen
import com.diegoroa.musicapp.ui.viewmodels.DetailViewModel
import com.diegoroa.musicapp.ui.viewmodels.DetailViewModelFactory
import com.diegoroa.musicapp.ui.viewmodels.HomeViewModel
import com.diegoroa.musicapp.ui.viewmodels.HomeViewModelFactory
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
// Sincronizado: Mantiene el ID como String para soportar los Hashes de la API real
data class DetailRoute(val id: String)

@Composable
fun MusicAppNavigation(navController: NavHostController) {
    val musicRepository = MusicRepository()

    NavHost(navController = navController, startDestination = HomeRoute) {
        composable<HomeRoute> {
            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModelFactory(musicRepository)
            )
            HomeScreen(
                viewModel = homeViewModel,
                // FORZAMOS LA CONVERSIÓN CON .toString():
                // No importa si desde HomeScreen viene un Int, un String o un objeto,
                // al poner id.toString() o el ID del objeto lo estandarizamos.
                onNavigateToDetail = { id ->
                    // Si en tu HomeScreen le pasas el id directamente, ponlo así:
                    navController.navigate(DetailRoute(id = id.toString()))
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()

            // CORREGIDO: Quitamos el .toString() ya que route.id ya es un String puro y entra directo al Factory
            val detailViewModel: DetailViewModel = viewModel(
                factory = DetailViewModelFactory(musicRepository, route.id)
            )

            DetailScreen(
                viewModel = detailViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}