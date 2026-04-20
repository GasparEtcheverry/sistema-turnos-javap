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

public class FormularioEliminarTurno extends JPanel {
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
    JButton jButtonEliminar;
    JButton jButtonVolver;

    public FormularioEliminarTurno(PanelManager panel) {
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
        jTextFieldIdPaciente.setEditable(false);
        formularioTurno.add(jLabelIdPaciente);
        formularioTurno.add(jTextFieldIdPaciente);

        jLabelIdMedico = new JLabel("ID Medico");
        jTextFieldIdMedico = new JTextField(20);
        jTextFieldIdMedico.setEditable(false);
        formularioTurno.add(jLabelIdMedico);
        formularioTurno.add(jTextFieldIdMedico);

        jLabelFecha = new JLabel("Fecha");
        jTextFieldFecha = new JTextField(20);
        jTextFieldFecha.setEditable(false);
        formularioTurno.add(jLabelFecha);
        formularioTurno.add(jTextFieldFecha);

        jLabelHora = new JLabel("Hora");
        jTextFieldHora = new JTextField(20);
        jTextFieldHora.setEditable(false);
        formularioTurno.add(jLabelHora);
        formularioTurno.add(jTextFieldHora);

        add(formularioTurno, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        jButtonSeleccionar = new JButton("Seleccionar de la lista");
        jButtonEliminar = new JButton("Eliminar turno");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonSeleccionar);
        panelBotones.add(jButtonEliminar);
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

        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jTextFieldId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Debe seleccionar un turno primero");
                    return;
                }

                int id = Integer.parseInt(jTextFieldId.getText());
                try {
                    serviceTurno.eliminar(id);
                    JOptionPane.showMessageDialog(null, "Turno eliminado correctamente");
                    jTextFieldId.setText("");
                    jTextFieldIdPaciente.setText("");
                    jTextFieldIdMedico.setText("");
                    jTextFieldFecha.setText("");
                    jTextFieldHora.setText("");
                    contenido.setRowCount(0);
                    cargarTurnos();
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar");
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
