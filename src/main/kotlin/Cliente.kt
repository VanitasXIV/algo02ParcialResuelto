import java.time.LocalDate
import java.time.Period
import java.time.temporal.ChronoUnit

class Cliente(
    val nombre: String,
    val fechaNacimiento: LocalDate,
    var saldo: Double = 0.0
) {
    val tarjetaViajera: TarjetaViajera = TarjetaViajera()

    fun edad(): Int = Period.between(fechaNacimiento, LocalDate.now()).years
    fun esMenor(): Boolean = edad() < 18
    fun esTercerEdad(): Boolean = edad() > 65
}