import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Main {
    private final List<Paciente> pacientes = new ArrayList<>();
    private final Agenda agenda = new Agenda();
    private final Recaudo recaudo = new Recaudo();

    private JFrame ventana;
    private DefaultTableModel modeloPacientes;
    private JComboBox<String> selectorTurno;
    private JComboBox<String> selectorFicha;
    private JSpinner spinnerVacunas;
    private JLabel etiquetaAtenciones;
    private JLabel etiquetaPerros;
    private JLabel etiquetaGatos;
    private JLabel etiquetaConejos;
    private JLabel etiquetaVacunas;
    private JLabel etiquetaRecaudado;
    private JTextAreaTurnos areaTurnos;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().ejecutar());
    }

    private void ejecutar() {
        cargarPacientesIniciales();

        ventana = new JFrame("Clínica Veterinaria San Roque");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(900, 620);
        ventana.setMinimumSize(new Dimension(800, 540));
        ventana.setLocationRelativeTo(null);

        JTabbedPane pestañas = new JTabbedPane();
        pestañas.setFont(pestañas.getFont().deriveFont(Font.PLAIN, 15f));
        pestañas.addTab("Pacientes", crearPanelPacientes());
        pestañas.addTab("Agenda y atención", crearPanelAtencion());
        pestañas.addTab("Cuadre del día", crearPanelCuadre());

        ventana.add(pestañas);
        actualizarTablasYSelectores();
        ventana.setVisible(true);
    }

    private void cargarPacientesIniciales() {
        pacientes.add(new Perro(1, "Firulais", 12, 30.0,
                new Dueño("Andrés Mora", "0991234567")));
        pacientes.add(new Gato(2, "Misha", 3, 4.5,
                new Dueño("Carla Vega", "0987654321")));
        pacientes.add(new Conejo(3, "Tambor", 2, 1.8,
                new Dueño("Carla Vega", "0987654321")));
        pacientes.add(new Perro(4, "Rocky", 4, 12.0,
                new Dueño("Pedro Ruiz", "0975551234")));
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Registrar nuevo paciente"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        JTextField nombreAnimal = new JTextField(18);
        JComboBox<String> especie = new JComboBox<>(new String[]{"perro", "gato", "conejo"});
        JSpinner edad = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        JSpinner peso = new JSpinner(new SpinnerNumberModel(1.0, 0.1, 300.0, 0.1));
        JTextField nombreDueño = new JTextField(18);
        JTextField telefono = new JTextField(18);

        agregarCampo(formulario, c, 0, "Nombre del animal:", nombreAnimal);
        agregarCampo(formulario, c, 1, "Especie:", especie);
        agregarCampo(formulario, c, 2, "Edad en años:", edad);
        agregarCampo(formulario, c, 3, "Peso en kg:", peso);
        agregarCampo(formulario, c, 4, "Nombre del dueño:", nombreDueño);
        agregarCampo(formulario, c, 5, "Teléfono:", telefono);

        JButton registrar = new JButton("Registrar paciente");
        c.gridx = 0;
        c.gridy = 6;
        c.gridwidth = 2;
        formulario.add(registrar, c);

        registrar.addActionListener(evento -> {
            try {
                String nombre = nombreAnimal.getText().trim();
                String dueño = nombreDueño.getText().trim();
                String telefonoDueño = telefono.getText().trim();
                if (nombre.isEmpty() || dueño.isEmpty() || telefonoDueño.isEmpty()) {
                    throw new IllegalArgumentException("Nombre, dueño y teléfono son obligatorios.");
                }

                int años = (Integer) edad.getValue();
                double kilos = ((Number) peso.getValue()).doubleValue();
                Paciente paciente;
                String especieSeleccionada = especie.getSelectedItem().toString();
                Dueño datosDueño = new Dueño(dueño, telefonoDueño);
                if ("perro".equals(especieSeleccionada)) {
                    paciente = new Perro(nombre, años, kilos, datosDueño);
                } else if ("gato".equals(especieSeleccionada)) {
                    paciente = new Gato(nombre, años, kilos, datosDueño);
                } else {
                    paciente = new Conejo(nombre, años, kilos, datosDueño);
                }

                pacientes.add(paciente);
                nombreAnimal.setText("");
                nombreDueño.setText("");
                telefono.setText("");
                edad.setValue(0);
                peso.setValue(1.0);
                actualizarTablasYSelectores();
                JOptionPane.showMessageDialog(ventana,
                        "Paciente registrado con la ficha " + paciente.getFicha() + ".",
                        "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            } catch (IllegalArgumentException error) {
                JOptionPane.showMessageDialog(ventana, error.getMessage(),
                        "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            }
        });

        modeloPacientes = new DefaultTableModel(
                new Object[]{"Ficha", "Nombre", "Especie", "Edad", "Peso", "Dueño", "Teléfono"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloPacientes);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setFont(tabla.getTableHeader().getFont().deriveFont(Font.BOLD));
        JScrollPane tablaScroll = new JScrollPane(tabla);

        JPanel buscador = new JPanel();
        JTextField buscarFicha = new JTextField(7);
        JTextField buscarDueño = new JTextField(18);
        JButton botonFicha = new JButton("Buscar ficha");
        JButton botonDueño = new JButton("Buscar por dueño");
        JButton mostrarTodos = new JButton("Mostrar todos");

        buscador.add(new JLabel("Ficha:"));
        buscador.add(buscarFicha);
        buscador.add(botonFicha);
        buscador.add(new JLabel("Dueño:"));
        buscador.add(buscarDueño);
        buscador.add(botonDueño);
        buscador.add(mostrarTodos);

        botonFicha.addActionListener(evento -> {
            try {
                int ficha = Integer.parseInt(buscarFicha.getText().trim());
                Paciente paciente = buscarPaciente(ficha);
                if (paciente == null) {
                    JOptionPane.showMessageDialog(ventana,
                            "No existe un paciente con la ficha " + ficha + ".",
                            "Ficha no encontrada", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    llenarTabla(List.of(paciente));
                }
            } catch (NumberFormatException error) {
                JOptionPane.showMessageDialog(ventana,
                        "Introduce un número de ficha válido.",
                        "Datos inválidos", JOptionPane.WARNING_MESSAGE);
            }
        });

        botonDueño.addActionListener(evento -> {
            String nombre = buscarDueño.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(ventana,
                        "Introduce el nombre del dueño.",
                        "Datos requeridos", JOptionPane.WARNING_MESSAGE);
                return;
            }
            List<Paciente> coincidencias = new ArrayList<>();
            for (Paciente paciente : pacientes) {
                if (paciente.getDueño().getNombre().equalsIgnoreCase(nombre)) {
                    coincidencias.add(paciente);
                }
            }
            if (coincidencias.isEmpty()) {
                JOptionPane.showMessageDialog(ventana,
                        "No se encontraron mascotas para ese dueño.",
                        "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            } else {
                llenarTabla(coincidencias);
            }
        });

        mostrarTodos.addActionListener(evento -> llenarTabla(pacientes));

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(buscador, BorderLayout.NORTH);
        derecha.add(tablaScroll, BorderLayout.CENTER);

        panel.add(formulario, BorderLayout.WEST);
        panel.add(derecha, BorderLayout.CENTER);
        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int fila,
                              String etiqueta, java.awt.Component componente) {
        c.gridx = 0;
        c.gridy = fila;
        c.gridwidth = 1;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        panel.add(componente, c);
    }

    private JPanel crearPanelAtencion() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel controles = new JPanel(new GridBagLayout());
        controles.setBorder(BorderFactory.createTitledBorder("Asignar turno y registrar atención"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        selectorTurno = new JComboBox<>();
        selectorFicha = new JComboBox<>();
        spinnerVacunas = new JSpinner(new SpinnerNumberModel(0, 0, 3, 1));
        JButton atender = new JButton("Asignar, atender y cobrar");

        c.gridx = 0;
        c.gridy = 0;
        controles.add(new JLabel("Turno disponible:"), c);
        c.gridx = 1;
        controles.add(selectorTurno, c);
        c.gridx = 0;
        c.gridy = 1;
        controles.add(new JLabel("Paciente:"), c);
        c.gridx = 1;
        controles.add(selectorFicha, c);
        c.gridx = 0;
        c.gridy = 2;
        controles.add(new JLabel("Cantidad de vacunas:"), c);
        c.gridx = 1;
        controles.add(spinnerVacunas, c);
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        controles.add(atender, c);

        atender.addActionListener(evento -> registrarAtencion());

        areaTurnos = new JTextAreaTurnos();
        areaTurnos.setBorder(BorderFactory.createTitledBorder("Estado de la agenda"));

        panel.add(controles, BorderLayout.WEST);
        panel.add(areaTurnos, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelCuadre() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(12, 12, 12, 12);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;

        etiquetaAtenciones = crearEtiquetaGrande("Atenciones: 0");
        etiquetaPerros = crearEtiquetaGrande("Perros atendidos: 0");
        etiquetaGatos = crearEtiquetaGrande("Gatos atendidos: 0");
        etiquetaConejos = crearEtiquetaGrande("Conejos atendidos: 0");
        etiquetaVacunas = crearEtiquetaGrande("Vacunas aplicadas: 0");
        etiquetaRecaudado = crearEtiquetaGrande("Total recaudado: $0.00");

        JLabel[] etiquetas = {etiquetaAtenciones, etiquetaPerros, etiquetaGatos,
                etiquetaConejos, etiquetaVacunas, etiquetaRecaudado};
        for (int i = 0; i < etiquetas.length; i++) {
            c.gridy = i;
            panel.add(etiquetas[i], c);
        }
        return panel;
    }

    private JLabel crearEtiquetaGrande(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 20));
        return etiqueta;
    }

    private void registrarAtencion() {
        if (selectorTurno.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(ventana,
                    "No quedan turnos disponibles.",
                    "Agenda completa", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (selectorFicha.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(ventana,
                    "No hay pacientes registrados.",
                    "Sin pacientes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String textoTurno = selectorTurno.getSelectedItem().toString();
        int indiceTurno = Integer.parseInt(textoTurno.substring(0, textoTurno.indexOf(" - "))) - 1;
        String textoFicha = selectorFicha.getSelectedItem().toString();
        int ficha = Integer.parseInt(textoFicha.substring(0, textoFicha.indexOf(" - ")));
        Paciente paciente = buscarPaciente(ficha);
        int vacunas = (Integer) spinnerVacunas.getValue();

        if (!agenda.asignarTurno(indiceTurno, paciente)) {
            JOptionPane.showMessageDialog(ventana,
                    "El turno seleccionado ya está ocupado.",
                    "Turno ocupado", JOptionPane.WARNING_MESSAGE);
            actualizarAgenda();
            return;
        }

        Atencion atencion = new Atencion(paciente, vacunas);
        recaudo.registrar(atencion);
        actualizarAgenda();
        actualizarCuadre();

        JOptionPane.showMessageDialog(ventana,
                "Turno: " + agenda.getTurnos().get(indiceTurno).getHora()
                        + "\nPaciente: " + paciente.getNombre()
                        + "\nConsulta: $" + atencion.getConsulta()
                        + "\nVacunas: $" + atencion.getVacunas()
                        + "\nTOTAL: $" + atencion.getTotal(),
                "Atención registrada", JOptionPane.INFORMATION_MESSAGE);
    }

    private Paciente buscarPaciente(int ficha) {
        for (Paciente paciente : pacientes) {
            if (paciente.getFicha() == ficha) {
                return paciente;
            }
        }
        return null;
    }

    private void llenarTabla(List<Paciente> lista) {
        modeloPacientes.setRowCount(0);
        for (Paciente paciente : lista) {
            modeloPacientes.addRow(new Object[]{
                    paciente.getFicha(),
                    paciente.getNombre(),
                    paciente.getEspecie(),
                    paciente.getEdad(),
                    String.format("%.2f kg", paciente.getPeso()),
                    paciente.getDueño().getNombre(),
                    paciente.getDueño().getTelefono()
            });
        }
    }

    private void actualizarTablasYSelectores() {
        if (modeloPacientes != null) {
            llenarTabla(pacientes);
        }
        if (selectorFicha != null) {
            selectorFicha.removeAllItems();
            for (Paciente paciente : pacientes) {
                selectorFicha.addItem(paciente.getFicha() + " - " + paciente.getNombre());
            }
        }
        actualizarAgenda();
        actualizarCuadre();
    }

    private void actualizarAgenda() {
        if (selectorTurno == null || areaTurnos == null) {
            return;
        }

        List<Integer> indicesDisponibles = new ArrayList<>();
        selectorTurno.removeAllItems();
        StringBuilder estado = new StringBuilder();
        for (int i = 0; i < agenda.getTurnos().size(); i++) {
            Turno turno = agenda.getTurnos().get(i);
            if (turno.estaDisponible()) {
                indicesDisponibles.add(i);
                selectorTurno.addItem((i + 1) + " - " + turno.getHora());
                estado.append("Disponible: ").append(turno.getHora()).append('\n');
            } else {
                estado.append("Ocupado: ")
                        .append(turno.getHora())
                        .append(" - ")
                        .append(turno.getPaciente().getNombre())
                        .append('\n');
            }
        }
        areaTurnos.setText(estado.toString());
    }

    private void actualizarCuadre() {
        if (etiquetaAtenciones == null) {
            return;
        }
        etiquetaAtenciones.setText("Atenciones: " + recaudo.getCantidadAtenciones());
        etiquetaPerros.setText("Perros atendidos: " + recaudo.contarPorEspecie("Perro"));
        etiquetaGatos.setText("Gatos atendidos: " + recaudo.contarPorEspecie("Gato"));
        etiquetaConejos.setText("Conejos atendidos: " + recaudo.contarPorEspecie("Conejo"));
        etiquetaVacunas.setText("Vacunas aplicadas: " + recaudo.contarVacunas());
        etiquetaRecaudado.setText("Total recaudado: $" + recaudo.getTotalRecaudado());
    }

    private static class JTextAreaTurnos extends javax.swing.JTextArea {
        JTextAreaTurnos() {
            super();
            setEditable(false);
            setFont(new Font("Monospaced", Font.PLAIN, 16));
            setMargin(new Insets(12, 12, 12, 12));
        }
    }
}
