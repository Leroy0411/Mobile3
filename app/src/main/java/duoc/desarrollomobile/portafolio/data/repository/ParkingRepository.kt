package duoc.desarrollomobile.portafolio.data.repository

import duoc.desarrollomobile.portafolio.data.local.ParkingSpotDao
import duoc.desarrollomobile.portafolio.data.local.ReservationDao
import duoc.desarrollomobile.portafolio.data.local.UserDao
import duoc.desarrollomobile.portafolio.data.model.ParkingSpot
import duoc.desarrollomobile.portafolio.data.model.Reservation
import duoc.desarrollomobile.portafolio.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repositorio para gestionar:
 *  - Usuarios
 *  - Estacionamientos
 *  - Reservas
 */
class ParkingRepository(
    private val userDao: UserDao,
    private val parkingSpotDao: ParkingSpotDao,
    private val reservationDao: ReservationDao
) {

    /** Flow con todos los estacionamientos libres */
    val availableSpots: Flow<List<ParkingSpot>> = parkingSpotDao.getAvailableSpots()

    /** Crea usuario si no existe por RUT, y devuelve su id */
    suspend fun getOrCreateUser(
        nombre: String,
        rut: String,
        telefono: String,
        email: String
    ): Long {
        val existing = userDao.getUserByRut(rut)
        if (existing != null) return existing.id

        val user = User(
            nombre = nombre,
            rut = rut,
            telefono = telefono,
            email = email
        )
        return userDao.insert(user)
    }

    /** Crea una reserva y marca el estacionamiento como ocupado */
    suspend fun crearReserva(
        userId: Long,
        parkingSpotNumber: Int,
        startTime: Long,
        endTime: Long? = null
    ) {
        // Verificar que el estacionamiento esté libre (sin reserva activa)
        val activeReservation = reservationDao.getActiveReservationForSpot(parkingSpotNumber)
        if (activeReservation != null) {
            throw IllegalStateException("El estacionamiento ya está reservado")
        }

        val reservation = Reservation(
            userId = userId,
            parkingSpotNumber = parkingSpotNumber,
            startTime = startTime,
            endTime = endTime
        )
        reservationDao.insert(reservation)

        // Marcar ocupado
        parkingSpotDao.setSpotOccupied(parkingSpotNumber, true)
    }
}
