package duoc.desarrollomobile.portafolio.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import duoc.desarrollomobile.portafolio.data.model.ParkingSpot
import kotlinx.coroutines.flow.Flow

/**
 * DAO para tabla parking_spots
 */
@Dao
interface ParkingSpotDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(spots: List<ParkingSpot>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(spot: ParkingSpot)

    @Update
    suspend fun update(spot: ParkingSpot)

    @Query("SELECT * FROM parking_spots ORDER BY numero ASC")
    fun getAllSpots(): Flow<List<ParkingSpot>>

    @Query("SELECT * FROM parking_spots WHERE ocupado = 0 ORDER BY numero ASC")
    fun getAvailableSpots(): Flow<List<ParkingSpot>>

    @Query("SELECT * FROM parking_spots WHERE numero = :numero LIMIT 1")
    suspend fun getSpotByNumber(numero: Int): ParkingSpot?

    @Query("UPDATE parking_spots SET ocupado = :ocupado WHERE numero = :numero")
    suspend fun setSpotOccupied(numero: Int, ocupado: Boolean)

    @Query("DELETE FROM parking_spots")
    suspend fun deleteAll()
}
