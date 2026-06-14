import java.time.LocalDateTime

abstract class Viaje(
    val origen: PuntoTeletransporte,
    val destino: PuntoTeletransporte,
    val fechaHora: LocalDateTime
) {
    val personas: MutableList<Cliente> = mutableListOf()
    val observers: MutableList<ObserverViaje> = mutableListOf()

    fun agregarPersona(cliente: Cliente) {
        validarIngreso(cliente)
        personas.add(cliente)
    }

    protected abstract fun validarIngreso(cliente: Cliente)

    fun agregarObserver(observer: ObserverViaje) = observers.add(observer)

    fun completar() {
        observers.forEach { it.viajeCompletado(this) }
    }
}