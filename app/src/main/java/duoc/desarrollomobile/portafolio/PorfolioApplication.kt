package duoc.desarrollomobile.portafolio

import android.app.Application
import duoc.desarrollomobile.portafolio.data.local.PortfolioDatabase

/**
 * Clase Application personalizada
 * Inicializa la base de datos de la aplicación.
 */
class PortfolioApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializar la base de datos (se crea en lazy cuando se accede)
        // Esta llamada garantiza que el esquema esté preparado al inicio.
        PortfolioDatabase.getDatabase(applicationContext)
    }
}
