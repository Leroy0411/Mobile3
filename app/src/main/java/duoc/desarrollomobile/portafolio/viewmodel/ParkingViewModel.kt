package duoc.desarrollomobile.portafolio.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import duoc.desarrollomobile.portafolio.data.local.PortfolioDatabase
import duoc.desarrollomobile.portafolio.data.model.ParkingSpot
import duoc.desarrollomobile.portafolio.data.repository.ParkingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * ViewModel para gestión de estacionamientos:
 *  - Lista de estacionamientos libres
 *  - Registro de usuario
 *  - Creación de reserva
 */
class ParkingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ParkingRepository

    private val _availableSpots = MutableStateFlow<List<ParkingSpot>>(emptyList())
    val availableSpots: StateFlow<List<ParkingSpot>> = _availableSpots.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    init {
        val db = PortfolioDatabase.getDatabase(application)
        repository = ParkingRepository(
            userDao = db.userDao(),
            parkingSpotDao = db.parkingSpotDao(),
            reservationDao = db.reservationDao()
        )

        // Suscribirse a los estacionamientos libres
        viewModelScope.launch {
            repository.availableSpots.collectLatest { spots ->
                _availableSpots.value = spots
            }
        }
    }

    /**
     * Intenta registrar usuario + reservar estacionamiento
     */
    fun reservar(
        nombre: String,
        rut: String,
        telefono: String,
        email: String,
        estacionamientoSeleccionado: Int?
    ) {
        if (nombre.isBlank() || rut.isBlank() || telefono.isBlank() || email.isBlank()) {
            _message.value = "Completa todos los campos del usuario."
            return
        }

        if (estacionamientoSeleccionado == null) {
            _message.value = "Selecciona un número de estacionamiento."
            return
        }

        // Validar que ese número está en la lista de libres
        val spotLibre = _availableSpots.value.any { it.numero == estacionamientoSeleccionado }
        if (!spotLibre) {
            _message.value = "El estacionamiento $estacionamientoSeleccionado no está libre."
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val userId = repository.getOrCreateUser(
                    nombre = nombre,
                    rut = rut,
                    telefono = telefono,
                    email = email
                )

                val now = System.currentTimeMillis()

                repository.crearReserva(
                    userId = userId,
                    parkingSpotNumber = estacionamientoSeleccionado,
                    startTime = now,
                    endTime = null
                )

                _message.value = "Reserva creada correctamente para el estacionamiento $estacionamientoSeleccionado."
            } catch (e: Exception) {
                val errorMsg = e.message ?: "desconocido"
                _message.value = "Error al crear la reserva: $errorMsg"
            } finally {
                _isLoading.value=false
            }
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}
