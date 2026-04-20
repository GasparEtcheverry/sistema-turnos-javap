package gui;

import entidades.Paciente;
import Service.ServicePaciente;
import Service.ServiceException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FormularioEliminar extends JPanel {
    ServicePaciente servicePaciente;
    PanelManager panel;

    JTable jTable;
    DefaultTableModel contenido;
    JScrollPane scrollPane;

    JLabel jLabelId;
    JLabel jLabelNombre;
    JLabel jLabelApellido;
    JLabel jLabelDni;

    JTextField jTextFieldId;
    JTextField jTextFieldNombre;
    JTextField jTextFieldApellido;
    JTextField jTextFieldDni;

    JButton jButtonSeleccionar;
    JButton jButtonEliminar;
    JButton jButtonVolver;

    public FormularioEliminar(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        servicePaciente = new ServicePaciente();

        setLayout(new BorderLayout());

        // Tabla con lista de pacientes (NO editable)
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
        contenido.addColumn("Nombre");
        contenido.addColumn("Apellido");
        contenido.addColumn("DNI");

        cargarPacientes();

        add(scrollPane, BorderLayout.NORTH);

        // Formulario (solo lectura)
        JPanel formularioPaciente = new JPanel();
        formularioPaciente.setLayout(new GridLayout(4, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        jTextFieldId.setEditable(false);
        formularioPaciente.add(jLabelId);
        formularioPaciente.add(jTextFieldId);

        jLabelNombre = new JLabel("Nombre");
        jTextFieldNombre = new JTextField(20);
        jTextFieldNombre.setEditable(false);
        formularioPaciente.add(jLabelNombre);
        formularioPaciente.add(jTextFieldNombre);

        jLabelApellido = new JLabel("Apellido");
        jTextFieldApellido = new JTextField(20);
        jTextFieldApellido.setEditable(false);
        formularioPaciente.add(jLabelApellido);
        formularioPaciente.add(jTextFieldApellido);

        jLabelDni = new JLabel("DNI");
        jTextFieldDni = new JTextField(20);
        jTextFieldDni.setEditable(false);
        formularioPaciente.add(jLabelDni);
        formularioPaciente.add(jTextFieldDni);

        add(formularioPaciente, BorderLayout.CENTER);

        // botones que vamos a utilizar
        JPanel panelBotones = new JPanel();

        jButtonSeleccionar = new JButton("Seleccionar de la lista");
        jButtonEliminar = new JButton("Eliminar paciente");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonSeleccionar);
        panelBotones.add(jButtonEliminar);
        panelBotones.add(jButtonVolver);

        add(panelBotones, BorderLayout.SOUTH);

        // listener para seleccionar
        jButtonSeleccionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int filaSeleccionada = jTable.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    jTextFieldId.setText(contenido.getValueAt(filaSeleccionada, 0).toString());
                    jTextFieldNombre.setText(contenido.getValueAt(filaSeleccionada, 1).toString());
                    jTextFieldApellido.setText(contenido.getValueAt(filaSeleccionada, 2).toString());
                    jTextFieldDni.setText(contenido.getValueAt(filaSeleccionada, 3).toString());
                } else {
                    JOptionPane.showMessageDialog(null, "Debe seleccionar un paciente de la lista");
                }
            }
        });

        // listener para eliminar
        jButtonEliminar.addActionListener(new ActionListener() {
            @Override //tomo el ID
            public void actionPerformed(ActionEvent e) {
                if (jTextFieldId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Debe seleccionar un paciente primero");
                    return;
                }

                int id = Integer.parseInt(jTextFieldId.getText());
                try {
                    servicePaciente.eliminar(id);
                    JOptionPane.showMessageDialog(null, "Paciente eliminado correctamente");
                    jTextFieldId.setText(""); //limpio el campo
                    jTextFieldNombre.setText(""); //limpio el campo
                    jTextFieldApellido.setText(""); //limpio el campo
                    jTextFieldDni.setText(""); //limpio el campo
                    contenido.setRowCount(0);
                    cargarPacientes(); //recargo la tabla
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar");
                }
            }
        });

        // listener para volver
        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(1);
            }
        });
    }

    private void cargarPacientes() {
        try {
            List<Paciente> pacientes = servicePaciente.consultarTodos();
            for (Paciente paciente : pacientes) {
                Object[] fila = new Object[4];
                fila[0] = paciente.getId();
                fila[1] = paciente.getNombre();
                fila[2] = paciente.getApellido();
                fila[3] = paciente.getDni();
                contenido.addRow(fila);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar pacientes");
        }
    }
}