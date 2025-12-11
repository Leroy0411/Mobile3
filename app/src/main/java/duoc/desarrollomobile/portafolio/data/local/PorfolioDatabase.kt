package duoc.desarrollomobile.portafolio.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import duoc.desarrollomobile.portafolio.data.model.ContactMessage
import duoc.desarrollomobile.portafolio.data.model.User
import duoc.desarrollomobile.portafolio.data.model.ParkingSpot
import duoc.desarrollomobile.portafolio.data.model.Reservation

/**
 * Base de datos Room para:
 *  - Mensajes de contacto
 *  - Gestión de estacionamientos (usuarios, estacionamientos, reservas)
 */
@Database(
    entities = [
        ContactMessage::class,
        User::class,
        ParkingSpot::class,
        Reservation::class
    ],
    version = 2,
    exportSchema = false
)
abstract class PortfolioDatabase : RoomDatabase() {

    // DAOs
    abstract fun contactMessageDao(): ContactMessageDao
    abstract fun userDao(): UserDao
    abstract fun parkingSpotDao(): ParkingSpotDao
    abstract fun reservationDao(): ReservationDao

    companion object {
        @Volatile
        private var INSTANCE: PortfolioDatabase? = null

        /**
         * Obtiene la instancia única de la base de datos
         * Patrón Singleton thread-safe
         */
        fun getDatabase(context: Context): PortfolioDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PortfolioDatabase::class.java,
                    "portfolio_database"
                )
                    .fallbackToDestructiveMigration() // En producción usar migraciones
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Poblar automáticamente los estacionamientos 1..120
                            for (numero in 1..120) {
                                db.execSQL(
                                    "INSERT INTO parking_spots (numero, ocupado) VALUES (" + numero + ", 0)"
                                )
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        /**
         * Método para testing - permite resetear la instancia
         */
        fun destroyInstance() {
            INSTANCE = null
        }
    }
}
