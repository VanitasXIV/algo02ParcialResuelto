class ServDistanciaImplementacion(
    val servicioExterno: ServicioDistanciaExterno
) : ServicioDistancia {

    val NUMERO_FIJO = 18
    val MILLAS_A_KM = 1.609344

    override fun calcularDistancia(
        origen: PuntoTeletransporte,
        destino: PuntoTeletransporte
    ): Double {
        val resultado = servicioExterno.distancia(origen.x, origen.y, NUMERO_FIJO)
        val millas = resultado.first + resultado.second / 10.0
        return millas * MILLAS_A_KM
    }
}