import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private final List<Turno> turnos = new ArrayList<>();

    public Agenda() {
        for (int hora = 9; hora <= 16; hora++) {
            turnos.add(new Turno(hora + ":00"));
        }
    }

    public List<Turno> getTurnos() {
        return turnos;
    }

    public List<Turno> getTurnosDisponibles() {
        List<Turno> disponibles = new ArrayList<>();
        for (Turno turno : turnos) {
            if (turno.estaDisponible()) {
                disponibles.add(turno);
            }
        }
        return disponibles;
    }

    public boolean asignarTurno(int indice, Paciente paciente) {
        if (indice < 0 || indice >= turnos.size()) {
            return false;
        }
        return turnos.get(indice).asignar(paciente);
    }
}
