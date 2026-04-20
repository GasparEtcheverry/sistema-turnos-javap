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

public class FormularioModificar extends JPanel {
    ServicePaciente servicePaciente;
    PanelManager panel;
    //creamos la tabla con pacientes
    JTable jTable;
    DefaultTableModel contenido;
    JScrollPane scrollPane;
 //campos que vamos a utilizar
    JLabel jLabelId;
    JLabel jLabelNombre;
    JLabel jLabelApellido;
    JLabel jLabelDni;
 //aca llenamos los campos
    JTextField jTextFieldId;
    JTextField jTextFieldNombre;
    JTextField jTextFieldApellido;
    JTextField jTextFieldDni;
 //declaramos los botones
    JButton jButtonSeleccionar;
    JButton jButtonGuardar;
    JButton jButtonVolver;

    public FormularioModificar(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        servicePaciente = new ServicePaciente();

        setLayout(new BorderLayout());

//creo la tabla que declare arriba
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

        // este es el formulario para modificar
        JPanel formularioPaciente = new JPanel();
        formularioPaciente.setLayout(new GridLayout(4, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        jTextFieldId.setEditable(false);
        formularioPaciente.add(jLabelId);
        formularioPaciente.add(jTextFieldId);

        jLabelNombre = new JLabel("Nombre");
        jTextFieldNombre = new JTextField(20);
        formularioPaciente.add(jLabelNombre);
        formularioPaciente.add(jTextFieldNombre);

        jLabelApellido = new JLabel("Apellido");
        jTextFieldApellido = new JTextField(20);
        formularioPaciente.add(jLabelApellido);
        formularioPaciente.add(jTextFieldApellido);

        jLabelDni = new JLabel("DNI");
        jTextFieldDni = new JTextField(20);
        formularioPaciente.add(jLabelDni);
        formularioPaciente.add(jTextFieldDni);

        add(formularioPaciente, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel();

        jButtonSeleccionar = new JButton("Seleccionar de la lista");
        jButtonGuardar = new JButton("Guardar cambios");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonSeleccionar);
        panelBotones.add(jButtonGuardar);
        panelBotones.add(jButtonVolver);

        add(panelBotones, BorderLayout.SOUTH);

        // Uso ekl Listener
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

        jButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Paciente paciente = new Paciente();
                paciente.setId(Integer.parseInt(jTextFieldId.getText()));
                paciente.setNombre(jTextFieldNombre.getText());
                paciente.setApellido(jTextFieldApellido.getText());
                paciente.setDni(jTextFieldDni.getText());
                try {
                    servicePaciente.modificar(paciente);
                    JOptionPane.showMessageDialog(null, "Paciente modificado correctamente");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                    contenido.setRowCount(0);
                    cargarPacientes();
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