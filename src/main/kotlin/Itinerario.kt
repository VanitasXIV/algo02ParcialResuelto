import java.time.LocalDateTime

class Itinerario(
    origen: PuntoTeletransporte,
    destino: PuntoTeletransporte,
    fechaHora: LocalDateTime,
    val puntosIntermedios: MutableList<PuntoTeletransporte> = mutableListOf(),
    val calculadorCosto: CalculadorCosto,
    val subItinerarios: MutableList<Itinerario> = mutableListOf()
) : Viaje(origen, destino, fechaHora) {

    override fun validarIngreso(cliente: Cliente) {
        validarSaldo(cliente)
        validarAntiguedadTarjeta(cliente)
    }

    fun validarSaldo(cliente: Cliente) {
        val costo = calculadorCosto.calcularCosto(this, cliente)
        if (cliente.saldo < costo)
            throw IllegalStateException("El cliente no tiene suficiente saldo")
    }

    fun validarAntiguedadTarjeta(cliente: Cliente) {
        if (!cliente.tarjetaViajera.tieneMasDe6Meses())
            throw IllegalStateException("La tarjeta debe tener más de 6 meses de antigüedad")
    }

    fun agregarSubItinerario(itinerario: Itinerario) = subItinerarios.add(itinerario)
}