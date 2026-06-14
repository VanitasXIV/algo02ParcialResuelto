interface CondicionDeCobro {
    fun aplicar(costo: Double, viaje: Viaje, cliente: Cliente): Double
}