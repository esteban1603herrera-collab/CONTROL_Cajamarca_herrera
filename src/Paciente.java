public abstract class Paciente {
    private static int siguienteFicha = 1;
    private static final java.util.Set<Integer> fichasUsadas = new java.util.HashSet<>();

    private final int ficha;
    private final String nombre;
    private final int edad;
    private final double peso;
    private final Dueño dueño;

    protected Paciente(String nombre, int edad, double peso, Dueño dueño) {
        this(siguienteFicha++, nombre, edad, peso, dueño);
    }

    protected Paciente(int ficha, String nombre, int edad, double peso, Dueño dueño) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del paciente no puede estar vacío.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        if (!Double.isFinite(peso) || peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        if (dueño == null) {
            throw new IllegalArgumentException("El dueño no puede ser nulo.");
        }
        if (fichasUsadas.contains(ficha)) {
            throw new IllegalArgumentException("La ficha ya está registrada.");
        }
        this.ficha = ficha;
        this.nombre = nombre.trim();
        this.edad = edad;
        this.peso = peso;
        this.dueño = dueño;
        fichasUsadas.add(ficha);
        siguienteFicha = ficha + 1;
    }

    public int getFicha() {
        return ficha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public Dueño getDueño() {
        return dueño;
    }

    public abstract String getEspecie();

    public abstract java.math.BigDecimal calcularConsulta();
}
