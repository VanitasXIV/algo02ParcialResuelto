interface ObserverViaje {
    fun viajeCompletado(viaje: Viaje)
}

class ObserverRegistrarCosto(
    val calculadorCosto: CalculadorCosto
) : ObserverViaje {
    override fun viajeCompletado(viaje: Viaje) {
        viaje.personas.forEach { cliente ->
            val costo = calculadorCosto.calcularCosto(viaje, cliente)
            cliente.saldo -= costo
        }
    }
}

class ObserverNotificarDeuda(
    val mailSender: MailSender,
    val limiteDeuda: Double
) : ObserverViaje {
    override fun viajeCompletado(viaje: Viaje) {
        viaje.personas
            .filter { it.saldo < -limiteDeuda }
            .forEach { cliente ->
                mailSender.enviarMail(
                    para = cliente.nombre,
                    asunto = "Saldo insuficiente",
                    cuerpo = "Su saldo actual es ${cliente.saldo}. Por favor recargue su tarjeta."
                )
            }
    }
}

class ObserverTotalesDistancia(
    val servicioDistancia: ServicioDistancia
) : ObserverViaje {
    val totales: MutableMap<String, Double> = mutableMapOf()

    override fun viajeCompletado(viaje: Viaje) {
        val distanciaKm = servicioDistancia.calcularDistancia(viaje.origen, viaje.destino)
        val mes = viaje.fechaHora.monthValue
        val anio = viaje.fechaHora.year

        viaje.personas.forEach { cliente ->
            val clave = "${cliente.nombre}-$mes-$anio"
            totales[clave] = (totales[clave] ?: 0.0) + distanciaKm
        }
    }

    fun totalPorClienteYMes(nombre: String, mes: Int, anio: Int): Double =
        totales["$nombre-$mes-$anio"] ?: 0.0
}