package gui;

import entidades.Paciente;
import Service.ServicePaciente;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioBuscar extends JPanel {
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

    JButton jButtonBuscar;
    JButton jButtonVolver;

    public FormularioBuscar(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        servicePaciente = new ServicePaciente();
        formularioPaciente = new JPanel();
        formularioPaciente.setLayout(new GridLayout(4, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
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

        JPanel panelBotones = new JPanel();

        jButtonBuscar = new JButton("Buscar");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonBuscar);
        panelBotones.add(jButtonVolver);

        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jTextFieldId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID");
                    return;
                }

                int id = Integer.parseInt(jTextFieldId.getText());
                try {
                    Paciente paciente = servicePaciente.consultar(id);
                    // verifico si tiene nombre y ahi lo elimino
                    if (paciente != null && paciente.getNombre() != null && !paciente.getNombre().isEmpty()) {
                        jTextFieldNombre.setText(paciente.getNombre());
                        jTextFieldApellido.setText(paciente.getApellido());
                        jTextFieldDni.setText(paciente.getDni());
                        JOptionPane.showMessageDialog(null, "Paciente encontrado");
                    } else { //si nlo lo encuentra
                        jTextFieldNombre.setText("");
                        jTextFieldApellido.setText("");
                        jTextFieldDni.setText("");
                        JOptionPane.showMessageDialog(null, "No se encontró el paciente");
                    }
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se encontró el paciente");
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
