package duoc.desarrollomobile.portafolio.ui.navigation

/**
 * Sealed class que define todas las pantallas de la aplicación
 * Solo se mantiene:
 *  - Contacto
 *  - Gestión de estacionamientos
 */
sealed class Screen(val route: String) {
    object Parking : Screen("parking")
    object Contact : Screen("contact")
}
