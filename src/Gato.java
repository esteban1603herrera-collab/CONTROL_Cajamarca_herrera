import java.math.BigDecimal;

public class Gato extends Paciente {
    public Gato(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    public Gato(int ficha, String nombre, int edad, double peso, Dueño dueño) {
        super(ficha, nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    public BigDecimal calcularConsulta() {
        return new BigDecimal("20.00");
    }
}
