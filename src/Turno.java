public class Turno {
    private final String hora;
    private Paciente paciente;

    public Turno(String hora) {
        this.hora = hora;
    }

    public String getHora() {
        return hora;
    }

    public boolean estaDisponible() {
        return paciente == null;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public boolean asignar(Paciente paciente) {
        if (!estaDisponible()) {
            return false;
        }
        this.paciente = paciente;
        return true;
    }
}
