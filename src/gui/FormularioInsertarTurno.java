package gui;

import entidades.Turno;
import entidades.Paciente;
import entidades.Medico;
import Service.ServiceTurno;
import Service.ServicePaciente;
import Service.ServiceMedico;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FormularioInsertarTurno extends JPanel {
    ServiceTurno serviceTurno;
    ServicePaciente servicePaciente;
    ServiceMedico serviceMedico;
    PanelManager panel;
    JPanel formularioTurno;

    JLabel jLabelId;
    JLabel jLabelPaciente;
    JLabel jLabelMedico;
    JLabel jLabelFecha;
    JLabel jLabelHora;

    JTextField jTextFieldId;
    JComboBox<String> jComboBoxPaciente;
    JComboBox<String> jComboBoxMedico;
    JTextField jTextFieldFecha;
    JTextField jTextFieldHora;

    JButton jButtonGuardar;
    JButton jButtonVolver;

    List<Paciente> listaPacientes;
    List<Medico> listaMedicos;

    public FormularioInsertarTurno(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceTurno = new ServiceTurno();
        servicePaciente = new ServicePaciente();
        serviceMedico = new ServiceMedico();

        formularioTurno = new JPanel();
        formularioTurno.setLayout(new GridLayout(6, 2, 10, 10));
        formularioTurno.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Campo ID
        jLabelId = new JLabel("ID del Turno:");
        jTextFieldId = new JTextField(20);
        formularioTurno.add(jLabelId);
        formularioTurno.add(jTextFieldId);

        // ComboBox de Pacientes
        jLabelPaciente = new JLabel("Seleccionar Paciente:");
        jComboBoxPaciente = new JComboBox<>();
        cargarPacientes();
        formularioTurno.add(jLabelPaciente);
        formularioTurno.add(jComboBoxPaciente);

        // ComboBox de Médicos
        jLabelMedico = new JLabel("Seleccionar Medico:");
        jComboBoxMedico = new JComboBox<>();
        cargarMedicos();
        formularioTurno.add(jLabelMedico);
        formularioTurno.add(jComboBoxMedico);

        // Campo Fecha
        jLabelFecha = new JLabel("Fecha (DD/MM/YYYY):");
        jTextFieldFecha = new JTextField(20);
        formularioTurno.add(jLabelFecha);
        formularioTurno.add(jTextFieldFecha);

        // Campo Hora
        jLabelHora = new JLabel("Hora (HH:MM):");
        jTextFieldHora = new JTextField(20);
        formularioTurno.add(jLabelHora);
        formularioTurno.add(jTextFieldHora);

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        jButtonGuardar = new JButton("Guardar Turno");
        jButtonGuardar.setFocusPainted(false);

        jButtonVolver = new JButton("Volver");
        jButtonVolver.setFocusPainted(false);

        panelBotones.add(jButtonGuardar);
        panelBotones.add(jButtonVolver);

        // Acción del botón Guardar
        jButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarTurno();
            }
        });

        // Acción del botón Volver
        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(1);
            }
        });

        setLayout(new BorderLayout());

        // Título
        JLabel titulo = new JLabel("REGISTRAR NUEVO TURNO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        add(titulo, BorderLayout.NORTH);
        add(formularioTurno, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // Método para cargar pacientes en el ComboBox
    private void cargarPacientes() {
        try {
            jComboBoxPaciente.removeAllItems();
            jComboBoxPaciente.addItem("-- Seleccione un paciente --");

            listaPacientes = servicePaciente.consultarTodos();

            if (listaPacientes.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No hay pacientes registrados. Por favor, registre pacientes primero.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                for (Paciente p : listaPacientes) {
                    String item = "ID: " + p.getId() + " - " + p.getNombre() + " " + p.getApellido() + " (DNI: " + p.getDni() + ")";
                    jComboBoxPaciente.addItem(item);
                }
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar pacientes: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar médicos en el ComboBox
    private void cargarMedicos() {
        try {
            jComboBoxMedico.removeAllItems();
            jComboBoxMedico.addItem("-- Seleccione un medico --");

            listaMedicos = serviceMedico.consultarTodos();

            if (listaMedicos.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No hay medicos registrados. Por favor, registre medicos primero.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                for (Medico m : listaMedicos) {
                    String item = "ID: " + m.getId() + " - Dr/a. " + m.getNombre() + " " + m.getApellido() + " (Mat: " + m.getMatricula() + ")";
                    jComboBoxMedico.addItem(item);
                }
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar medicos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    private void guardarTurno() {
        try {

            if (jTextFieldId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Por favor, ingrese el ID del turno",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                jTextFieldId.requestFocus();
                return;
            }


            if (jComboBoxPaciente.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(null,
                        "Por favor, seleccione un paciente",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }


            if (jComboBoxMedico.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(null,
                        "Por favor, seleccione un medico",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }


            if (jTextFieldFecha.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Por favor, ingrese la fecha",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                jTextFieldFecha.requestFocus();
                return;
            }


            if (jTextFieldHora.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Por favor, ingrese la hora",
                        "Campo requerido",
                        JOptionPane.WARNING_MESSAGE);
                jTextFieldHora.requestFocus();
                return;
            }


            Turno turno = new Turno();
            turno.setId(Integer.parseInt(jTextFieldId.getText()));


            int indicePaciente = jComboBoxPaciente.getSelectedIndex() - 1;
            turno.setIdPaciente(listaPacientes.get(indicePaciente).getId());


            int indiceMedico = jComboBoxMedico.getSelectedIndex() - 1;
            turno.setIdMedico(listaMedicos.get(indiceMedico).getId());


            String fechaIngresada = jTextFieldFecha.getText().trim();
            String fechaConvertida = convertirFecha(fechaIngresada);
            turno.setFecha(fechaConvertida);

            turno.setHora(jTextFieldHora.getText().trim());


            serviceTurno.insertar(turno);

            JOptionPane.showMessageDialog(null,
                    "Turno registrado exitosamente\n\n" +
                            "Paciente: " + listaPacientes.get(indicePaciente).getNombre() + " " + listaPacientes.get(indicePaciente).getApellido() + "\n" +
                            "Medico: Dr/a. " + listaMedicos.get(indiceMedico).getNombre() + " " + listaMedicos.get(indiceMedico).getApellido() + "\n" +
                            "Fecha: " + fechaIngresada + " a las " + jTextFieldHora.getText(),
                    "Exito",
                    JOptionPane.INFORMATION_MESSAGE);


            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: El ID debe ser un numero valido",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE);
        } catch (ServiceException s) {
            JOptionPane.showMessageDialog(null,
                    "Error al guardar turno: " + s.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error inesperado: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }


    private String convertirFecha(String fecha) throws IllegalArgumentException {
        try {
            String[] partes = fecha.split("/");
            if (partes.length != 3) {
                throw new IllegalArgumentException("Formato de fecha invalido");
            }
            String dia = partes[0];
            String mes = partes[1];
            String anio = partes[2];


            Integer.parseInt(dia);
            Integer.parseInt(mes);
            Integer.parseInt(anio);


            if (dia.length() == 1) dia = "0" + dia;
            if (mes.length() == 1) mes = "0" + mes;

            return anio + "-" + mes + "-" + dia;
        } catch (Exception e) {
            throw new IllegalArgumentException("Formato de fecha invalido. Use DD/MM/YYYY");
        }
    }


    private void limpiarCampos() {
        jTextFieldId.setText("");
        jComboBoxPaciente.setSelectedIndex(0);
        jComboBoxMedico.setSelectedIndex(0);
        jTextFieldFecha.setText("");
        jTextFieldHora.setText("");
        jTextFieldId.requestFocus();
    }
}