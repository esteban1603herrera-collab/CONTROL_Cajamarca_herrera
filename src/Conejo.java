import java.math.BigDecimal;

public class Conejo extends Paciente {
    public Conejo(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    public Conejo(int ficha, String nombre, int edad, double peso, Dueño dueño) {
        super(ficha, nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    public BigDecimal calcularConsulta() {
        return new BigDecimal("18.00");
    }
}
