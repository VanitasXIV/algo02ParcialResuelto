class CalculadorCosto(
    val condiciones: MutableList<CondicionDeCobro> = mutableListOf()
) {
    val COSTO_BASE = 5.0

    fun calcularCosto(viaje: Viaje, cliente: Cliente): Double =
        condiciones.fold(COSTO_BASE) { costoActual, condicion ->
            condicion.aplicar(costoActual, viaje, cliente)
        }

    fun agregarCondicion(condicion: CondicionDeCobro) = condiciones.add(condicion)
    fun quitarCondicion(condicion: CondicionDeCobro) = condiciones.remove(condicion)
}