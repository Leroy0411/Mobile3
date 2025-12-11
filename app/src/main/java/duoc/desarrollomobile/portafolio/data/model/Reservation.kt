package duoc.desarrollomobile.portafolio.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Reserva de un estacionamiento hecha por un usuario
 */
@Entity(
    tableName = "reservations",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ParkingSpot::class,
            parentColumns = ["numero"],
            childColumns = ["parkingSpotNumber"],
            onDelete = ForeignKey.NO_ACTION
        )
    ],
    indices = [
        Index("userId"),
        Index("parkingSpotNumber")
    ]
)
data class Reservation(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val userId: Long,
    val parkingSpotNumber: Int,
    val startTime: Long,
    val endTime: Long? = null
)
