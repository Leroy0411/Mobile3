package duoc.desarrollomobile.portafolio.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import duoc.desarrollomobile.portafolio.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * DAO para tabla users
 */
@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User): Long

    @Query("SELECT * FROM users ORDER BY nombre ASC")
    fun getAllUsers(): Flow<List<User>>

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Long): User?

    @Query("SELECT * FROM users WHERE rut = :rut LIMIT 1")
    suspend fun getUserByRut(rut: String): User?

    @Query("DELETE FROM users")
    suspend fun deleteAll()
}
