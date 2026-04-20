package gui;

import entidades.Medico;
import Service.ServiceMedico;
import Service.ServiceException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FormularioModificarMedico extends JPanel {
    ServiceMedico serviceMedico;
    PanelManager panel;

    JTable jTable;
    DefaultTableModel contenido;
    JScrollPane scrollPane;

    JLabel jLabelId;
    JLabel jLabelNombre;
    JLabel jLabelApellido;
    JLabel jLabelDni;
    JLabel jLabelMatricula;
    JLabel jLabelValor;

    JTextField jTextFieldId;
    JTextField jTextFieldNombre;
    JTextField jTextFieldApellido;
    JTextField jTextFieldDni;
    JTextField jTextFieldMatricula;
    JTextField jTextFieldValor;

    JButton jButtonSeleccionar;
    JButton jButtonGuardar;
    JButton jButtonVolver;

    public FormularioModificarMedico(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceMedico = new ServiceMedico();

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
        contenido.addColumn("Nombre");
        contenido.addColumn("Apellido");
        contenido.addColumn("DNI");
        contenido.addColumn("Matricula");
        contenido.addColumn("Valor Consulta");

        cargarMedicos();

        add(scrollPane, BorderLayout.NORTH);

        JPanel formularioMedico = new JPanel();
        formularioMedico.setLayout(new GridLayout(6, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        jTextFieldId.setEditable(false);
        formularioMedico.add(jLabelId);
        formularioMedico.add(jTextFieldId);

        jLabelNombre = new JLabel("Nombre");
        jTextFieldNombre = new JTextField(20);
        formularioMedico.add(jLabelNombre);
        formularioMedico.add(jTextFieldNombre);

        jLabelApellido = new JLabel("Apellido");
        jTextFieldApellido = new JTextField(20);
        formularioMedico.add(jLabelApellido);
        formularioMedico.add(jTextFieldApellido);

        jLabelDni = new JLabel("DNI");
        jTextFieldDni = new JTextField(20);
        formularioMedico.add(jLabelDni);
        formularioMedico.add(jTextFieldDni);

        jLabelMatricula = new JLabel("Matricula");
        jTextFieldMatricula = new JTextField(20);
        formularioMedico.add(jLabelMatricula);
        formularioMedico.add(jTextFieldMatricula);

        jLabelValor = new JLabel("Valor Consulta");
        jTextFieldValor = new JTextField(20);
        formularioMedico.add(jLabelValor);
        formularioMedico.add(jTextFieldValor);

        add(formularioMedico, BorderLayout.CENTER);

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
                    jTextFieldNombre.setText(contenido.getValueAt(filaSeleccionada, 1).toString());
                    jTextFieldApellido.setText(contenido.getValueAt(filaSeleccionada, 2).toString());
                    jTextFieldDni.setText(contenido.getValueAt(filaSeleccionada, 3).toString());
                    jTextFieldMatricula.setText(contenido.getValueAt(filaSeleccionada, 4).toString());
                    jTextFieldValor.setText(contenido.getValueAt(filaSeleccionada, 5).toString());
                } else {
                    JOptionPane.showMessageDialog(null, "Debe seleccionar un médico de la lista");
                }
            }
        });

        jButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Medico medico = new Medico();
                medico.setId(Integer.parseInt(jTextFieldId.getText()));
                medico.setNombre(jTextFieldNombre.getText());
                medico.setApellido(jTextFieldApellido.getText());
                medico.setDni(jTextFieldDni.getText());
                medico.setMatricula(jTextFieldMatricula.getText());
                medico.setValorConsulta(Double.parseDouble(jTextFieldValor.getText()));
                try {
                    serviceMedico.modificar(medico);
                    JOptionPane.showMessageDialog(null, "Médico modificado correctamente");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                    jTextFieldMatricula.setText("");
                    jTextFieldValor.setText("");
                    contenido.setRowCount(0);
                    cargarMedicos();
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

    private void cargarMedicos() {
        try {
            List<Medico> medicos = serviceMedico.consultarTodos();
            for (Medico medico : medicos) {
                Object[] fila = new Object[6];
                fila[0] = medico.getId();
                fila[1] = medico.getNombre();
                fila[2] = medico.getApellido();
                fila[3] = medico.getDni();
                fila[4] = medico.getMatricula();
                fila[5] = medico.getValorConsulta();
                contenido.addRow(fila);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar médicos");
        }
    }
}
