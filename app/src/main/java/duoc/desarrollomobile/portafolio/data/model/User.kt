package duoc.desarrollomobile.portafolio.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Usuario registrado en el sistema de estacionamientos
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nombre: String,
    val rut: String,
    val telefono: String,
    val email: String
)
