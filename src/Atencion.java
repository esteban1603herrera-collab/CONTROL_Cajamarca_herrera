import java.math.BigDecimal;
import java.math.RoundingMode;

public class Atencion {
    private static final BigDecimal PRECIO_VACUNA = new BigDecimal("12.00");
    private static final BigDecimal DESCUENTO_ABUELITO = new BigDecimal("0.15");

    private final Paciente paciente;
    private final int cantidadVacunas;
    private final BigDecimal consulta;
    private final BigDecimal vacunas;
    private final BigDecimal total;

    public Atencion(Paciente paciente, int cantidadVacunas) {
        if (paciente == null) {
            throw new IllegalArgumentException("Debe seleccionar un paciente.");
        }
        if (cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("Las vacunas deben ser entre 0 y 3.");
        }

        this.paciente = paciente;
        this.cantidadVacunas = cantidadVacunas;

        BigDecimal consultaCalculada = paciente.calcularConsulta();
        if (paciente.getEdad() >= 10) {
            BigDecimal descuento = consultaCalculada.multiply(DESCUENTO_ABUELITO);
            consultaCalculada = consultaCalculada.subtract(descuento);
        }
        this.consulta = consultaCalculada.setScale(2, RoundingMode.HALF_UP);
        this.vacunas = PRECIO_VACUNA.multiply(new BigDecimal(cantidadVacunas))
                .setScale(2, RoundingMode.HALF_UP);
        this.total = consulta.add(vacunas).setScale(2, RoundingMode.HALF_UP);
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }

    public BigDecimal getConsulta() {
        return consulta;
    }

    public BigDecimal getVacunas() {
        return vacunas;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
