import java.time.LocalDate
import java.time.temporal.ChronoUnit

class TarjetaViajera(
    val fechaAdquisicion: LocalDate = LocalDate.now()
) {
    fun mesesDeAntiguedad(): Long =
        ChronoUnit.MONTHS.between(fechaAdquisicion, LocalDate.now())

    fun tieneMasDe6Meses(): Boolean = mesesDeAntiguedad() >= 6
}