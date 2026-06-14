class RecargoHorarioPico : CondicionDeCobro {
    override fun aplicar(costo: Double, viaje: Viaje, cliente: Cliente): Double {
        val hora = viaje.fechaHora.hour
        return if (hora in 7..10 || hora in 16..19) costo + 2.0 else costo
    }
}