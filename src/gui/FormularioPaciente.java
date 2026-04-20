package gui;

import entidades.Paciente;
import Service.ServicePaciente;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioPaciente extends JPanel {
    ServicePaciente servicePaciente;
    PanelManager panel;
    JPanel formularioPaciente;

    JLabel jLabelId;
    JLabel jLabelNombre;
    JLabel jLabelApellido;
    JLabel jLabelDni;

    JTextField jTextFieldId;
    JTextField jTextFieldNombre;
    JTextField jTextFieldApellido;
    JTextField jTextFieldDni;

    JButton jButtonInsertar;
    JButton jButtonModificar;
    JButton jButtonEliminar;
    JButton jButtonBuscar;
    JButton jButtonReporte;

    public FormularioPaciente(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        servicePaciente = new ServicePaciente();
        formularioPaciente = new JPanel();
        formularioPaciente.setLayout(new GridLayout(4, 2));

        // ✅ AGREGADO: Campo ID
        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        formularioPaciente.add(jLabelId);
        formularioPaciente.add(jTextFieldId);

        // Campo Nombre
        jLabelNombre = new JLabel("Nombre");
        jTextFieldNombre = new JTextField(20);
        formularioPaciente.add(jLabelNombre);
        formularioPaciente.add(jTextFieldNombre);

        // ✅ AGREGADO: Campo Apellido
        jLabelApellido = new JLabel("Apellido");
        jTextFieldApellido = new JTextField(20);
        formularioPaciente.add(jLabelApellido);
        formularioPaciente.add(jTextFieldApellido);

        // ✅ AGREGADO: Campo DNI
        jLabelDni = new JLabel("DNI");
        jTextFieldDni = new JTextField(20);
        formularioPaciente.add(jLabelDni);
        formularioPaciente.add(jTextFieldDni);

        JPanel panelBotones = new JPanel();

        // ✅ AGREGADO: Todos los botones del CRUD
        jButtonInsertar = new JButton("Insertar Paciente");
        jButtonModificar = new JButton("Modificar Paciente");
        jButtonEliminar = new JButton("Eliminar Paciente");
        jButtonBuscar = new JButton("Buscar Paciente");
        jButtonReporte = new JButton("Lista Pacientes");

        panelBotones.add(jButtonInsertar);
        panelBotones.add(jButtonModificar);
        panelBotones.add(jButtonEliminar);
        panelBotones.add(jButtonBuscar);
        panelBotones.add(jButtonReporte);

        jButtonInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Paciente paciente = new Paciente();
                paciente.setId(Integer.parseInt(jTextFieldId.getText()));
                paciente.setNombre(jTextFieldNombre.getText());
                paciente.setApellido(jTextFieldApellido.getText());
                paciente.setDni(jTextFieldDni.getText());
                try {
                    servicePaciente.insertar(paciente);
                    JOptionPane.showMessageDialog(null, "Paciente insertado");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo guardar");
                }
            }
        });

        jButtonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Paciente paciente = new Paciente();
                paciente.setId(Integer.parseInt(jTextFieldId.getText()));
                paciente.setNombre(jTextFieldNombre.getText());
                paciente.setApellido(jTextFieldApellido.getText());
                paciente.setDni(jTextFieldDni.getText());
                try {
                    servicePaciente.modificar(paciente);
                    JOptionPane.showMessageDialog(null, "Paciente modificado");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo modificar");
                }
            }
        });

        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(jTextFieldId.getText());
                try {
                    servicePaciente.eliminar(id);
                    JOptionPane.showMessageDialog(null, "Paciente eliminado");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar");
                }
            }
        });

        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(jTextFieldId.getText());
                try {
                    Paciente paciente = servicePaciente.consultar(id);
                    jTextFieldNombre.setText(paciente.getNombre());
                    jTextFieldApellido.setText(paciente.getApellido());
                    jTextFieldDni.setText(paciente.getDni());
                    JOptionPane.showMessageDialog(null, "Paciente encontrado");
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se encontró el paciente");
                }
            }
        });



        jButtonReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(2);
            }
        });

        setLayout(new BorderLayout());
        add(formularioPaciente, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
