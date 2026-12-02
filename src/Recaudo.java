import java.math.BigDecimal;

public class Recaudo {
    private final java.util.List<Atencion> atenciones = new java.util.ArrayList<>();

    public void registrar(Atencion atencion) {
        atenciones.add(atencion);
    }

    public int getCantidadAtenciones() {
        return atenciones.size();
    }

    public int contarVacunas() {
        int total = 0;
        for (Atencion atencion : atenciones) {
            total += atencion.getCantidadVacunas();
        }
        return total;
    }

    public int contarPorEspecie(String especie) {
        int total = 0;
        for (Atencion atencion : atenciones) {
            if (atencion.getPaciente().getEspecie().equalsIgnoreCase(especie)) {
                total++;
            }
        }
        return total;
    }

    public BigDecimal getTotalRecaudado() {
        BigDecimal total = BigDecimal.ZERO;
        for (Atencion atencion : atenciones) {
            total = total.add(atencion.getTotal());
        }
        return total.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
