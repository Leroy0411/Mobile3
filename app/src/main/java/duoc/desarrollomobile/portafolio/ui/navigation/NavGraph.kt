package duoc.desarrollomobile.portafolio.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import duoc.desarrollomobile.portafolio.ui.screens.contact.ContactScreen
import duoc.desarrollomobile.portafolio.ui.screens.parking.ParkingScreen

/**
 * Configuración del grafo de navegación de la aplicación
 * Solo incluye:
 *  - Pantalla de gestión de estacionamientos
 *  - Pantalla de contacto
 */
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Parking.route
    ) {
        // Pantalla Parking
        composable(route = Screen.Parking.route) {
            ParkingScreen(navController = navController)
        }

        // Pantalla Contact
        composable(route = Screen.Contact.route) {
            ContactScreen(navController = navController)
        }
    }
}
