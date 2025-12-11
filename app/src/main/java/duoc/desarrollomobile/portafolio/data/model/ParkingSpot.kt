package duoc.desarrollomobile.portafolio.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Espacio de estacionamiento (del 1 al 120)
 */
@Entity(tableName = "parking_spots")
data class ParkingSpot(
    @PrimaryKey
    val numero: Int,              // 1..120
    val ocupado: Boolean = false  // true si está reservado/ocupado
)
