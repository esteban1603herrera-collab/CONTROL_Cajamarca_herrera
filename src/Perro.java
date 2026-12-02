import java.math.BigDecimal;

public class Perro extends Paciente {
    public Perro(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    public Perro(int ficha, String nombre, int edad, double peso, Dueño dueño) {
        super(ficha, nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public BigDecimal calcularConsulta() {
        BigDecimal consulta = new BigDecimal("25.00");
        if (getPeso() > 25.0) {
            consulta = consulta.add(new BigDecimal("5.00"));
        }
        return consulta;
    }
}
