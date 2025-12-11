package duoc.desarrollomobile.portafolio.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import duoc.desarrollomobile.portafolio.data.model.Reservation
import kotlinx.coroutines.flow.Flow

/**
 * DAO para tabla reservations
 */
@Dao
interface ReservationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reservation: Reservation): Long

    @Query("SELECT * FROM reservations ORDER BY startTime DESC")
    fun getAllReservations(): Flow<List<Reservation>>

    @Query("SELECT * FROM reservations WHERE userId = :userId ORDER BY startTime DESC")
    fun getReservationsByUser(userId: Long): Flow<List<Reservation>>

    @Query("SELECT * FROM reservations WHERE parkingSpotNumber = :spotNumber ORDER BY startTime DESC")
    fun getReservationsBySpot(spotNumber: Int): Flow<List<Reservation>>

    @Query(
        """
        SELECT * FROM reservations
        WHERE parkingSpotNumber = :spotNumber
        AND endTime IS NULL
        ORDER BY startTime DESC
        LIMIT 1
        """
    )
    suspend fun getActiveReservationForSpot(spotNumber: Int): Reservation?

    @Query("DELETE FROM reservations")
    suspend fun deleteAll()
}
