class DescuentoMenor : CondicionDeCobro {
    override fun aplicar(costo: Double, viaje: Viaje, cliente: Cliente): Double =
        if (cliente.esMenor()) costo * 0.70 else costo
}