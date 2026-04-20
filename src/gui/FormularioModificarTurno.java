package gui;

import entidades.Turno;
import Service.ServiceTurno;
import Service.ServiceException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FormularioModificarTurno extends JPanel {
    ServiceTurno serviceTurno;
    PanelManager panel;

    JTable jTable;
    DefaultTableModel contenido;
    JScrollPane scrollPane;

    JLabel jLabelId;
    JLabel jLabelIdPaciente;
    JLabel jLabelIdMedico;
    JLabel jLabelFecha;
    JLabel jLabelHora;

    JTextField jTextFieldId;
    JTextField jTextFieldIdPaciente;
    JTextField jTextFieldIdMedico;
    JTextField jTextFieldFecha;
    JTextField jTextFieldHora;

    JButton jButtonSeleccionar;
    JButton jButtonGuardar;
    JButton jButtonVolver;

    public FormularioModificarTurno(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceTurno = new ServiceTurno();

        setLayout(new BorderLayout());

        contenido = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTable = new JTable(contenido);
        scrollPane = new JScrollPane();
        scrollPane.setViewportView(jTable);

        contenido.addColumn("ID");
        contenido.addColumn("ID Paciente");
        contenido.addColumn("ID Medico");
        contenido.addColumn("Fecha");
        contenido.addColumn("Hora");

        cargarTurnos();

        add(scrollPane, BorderLayout.NORTH);

        JPanel formularioTurno = new JPanel();
        formularioTurno.setLayout(new GridLayout(5, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        jTextFieldId.setEditable(false);
        formularioTurno.add(jLabelId);
        formularioTurno.add(jTextFieldId);

        jLabelIdPaciente = new JLabel("ID Paciente");
        jTextFieldIdPaciente = new JTextField(20);
        formularioTurno.add(jLabelIdPaciente);
        formularioTurno.add(jTextFieldIdPaciente);

        jLabelIdMedico = new JLabel("ID Medico");
        jTextFieldIdMedico = new JTextField(20);
        formularioTurno.add(jLabelIdMedico);
        formularioTurno.add(jTextFieldIdMedico);

        jLabelFecha = new JLabel("Fecha (YYYY-MM-DD)");
        jTextFieldFecha = new JTextField(20);
        formularioTurno.add(jLabelFecha);
        formularioTurno.add(jTextFieldFecha);

        jLabelHora = new JLabel("Hora (HH:MM)");
        jTextFieldHora = new JTextField(20);
        formularioTurno.add(jLabelHora);
        formularioTurno.add(jTextFieldHora);

        add(formularioTurno, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        jButtonSeleccionar = new JButton("Seleccionar de la lista");
        jButtonGuardar = new JButton("Guardar cambios");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonSeleccionar);
        panelBotones.add(jButtonGuardar);
        panelBotones.add(jButtonVolver);

        add(panelBotones, BorderLayout.SOUTH);

        jButtonSeleccionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    jTextFieldId.setText(contenido.getValueAt(filaSeleccionada, 0).toString());
                    jTextFieldIdPaciente.setText(contenido.getValueAt(filaSeleccionada, 1).toString());
                    jTextFieldIdMedico.setText(contenido.getValueAt(filaSeleccionada, 2).toString());
                    jTextFieldFecha.setText(contenido.getValueAt(filaSeleccionada, 3).toString());
                    jTextFieldHora.setText(contenido.getValueAt(filaSeleccionada, 4).toString());
                } else {
                    JOptionPane.showMessageDialog(null, "Debe seleccionar un turno de la lista");
                }
            }
        });

        jButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Turno turno = new Turno();
                turno.setId(Integer.parseInt(jTextFieldId.getText()));
                turno.setIdPaciente(Integer.parseInt(jTextFieldIdPaciente.getText()));
                turno.setIdMedico(Integer.parseInt(jTextFieldIdMedico.getText()));
                turno.setFecha(jTextFieldFecha.getText());
                turno.setHora(jTextFieldHora.getText());
                try {
                    serviceTurno.modificar(turno);
                    JOptionPane.showMessageDialog(null, "Turno modificado correctamente");
                    jTextFieldId.setText("");
                    jTextFieldIdPaciente.setText("");
                    jTextFieldIdMedico.setText("");
                    jTextFieldFecha.setText("");
                    jTextFieldHora.setText("");
                    contenido.setRowCount(0);
                    cargarTurnos();
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo modificar");
                }
            }
        });

        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(1);
            }
        });
    }

    private void cargarTurnos() {
        try {
            List<Turno> turnos = serviceTurno.consultarTodos();
            for (Turno turno : turnos) {
                Object[] fila = new Object[5];
                fila[0] = turno.getId();
                fila[1] = turno.getIdPaciente();
                fila[2] = turno.getIdMedico();
                fila[3] = turno.getFecha();
                fila[4] = turno.getHora();
                contenido.addRow(fila);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar turnos");
        }
    }
}
