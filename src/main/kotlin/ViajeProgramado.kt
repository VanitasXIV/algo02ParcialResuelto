import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class ViajeProgramado(
    origen: PuntoTeletransporte,
    destino: PuntoTeletransporte,
    fechaHora: LocalDateTime,
    val capacidadMaxima: Int,
    val topeDeuda: Double
) : Viaje(origen, destino, fechaHora) {

    override fun validarIngreso(cliente: Cliente) {
        validarTiempoAntesDeSalida()
        validarCapacidad()
        validarDeuda(cliente)
    }

    fun validarTiempoAntesDeSalida() {
        val horasHastaSalida = ChronoUnit.HOURS.between(LocalDateTime.now(), fechaHora)
        if (horasHastaSalida < 2)
            throw IllegalStateException("No se puede ingresar a menos de 2 horas de la salida")
    }

    fun validarCapacidad() {
        if (personas.size >= capacidadMaxima)
            throw IllegalStateException("El viaje está completo")
    }

    fun validarDeuda(cliente: Cliente) {
        if (cliente.saldo < -topeDeuda)
            throw IllegalStateException("El cliente supera el saldo deudor permitido")
    }

    fun bajarPersona(cliente: Cliente) = personas.remove(cliente)
}