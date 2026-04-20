package gui;

import entidades.Paciente;
import Service.ServicePaciente;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioInsertar extends JPanel {
    ServicePaciente servicePaciente;
    PanelManager panel;
    JPanel formularioPaciente;
// antes de completar tecto
    JLabel jLabelId;
    JLabel jLabelNombre;
    JLabel jLabelApellido;
    JLabel jLabelDni;
    //donde completo el texto
    JTextField jTextFieldId;
    JTextField jTextFieldNombre;
    JTextField jTextFieldApellido;
    JTextField jTextFieldDni;
//botones
    JButton jButtonGuardar;
    JButton jButtonVolver;

    public FormularioInsertar(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        servicePaciente = new ServicePaciente();
        formularioPaciente = new JPanel();
        formularioPaciente.setLayout(new GridLayout(4, 2));
//agrego los campos que voy a tener
        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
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
//creo el panel de los botones
        JPanel panelBotones = new JPanel();

        jButtonGuardar = new JButton("Guardar");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonGuardar);
        panelBotones.add(jButtonVolver);

        jButtonGuardar.addActionListener(new ActionListener() {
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

                    JOptionPane.showMessageDialog(null, "El ID ya esta en uso");
                }
            }
        });

        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(1);
            }
        });

        setLayout(new BorderLayout());
        add(formularioPaciente, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}