class DescuentoTerceraEdad : CondicionDeCobro {
    override fun aplicar(costo: Double, viaje: Viaje, cliente: Cliente): Double =
        if (cliente.esTercerEdad()) costo * 0.50 else costo
}