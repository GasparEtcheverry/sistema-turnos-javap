package gui;

import entidades.Turno;
import Service.ServiceTurno;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioBuscarTurno extends JPanel {
    ServiceTurno serviceTurno;
    PanelManager panel;
    JPanel formularioTurno;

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

    JButton jButtonBuscar;
    JButton jButtonVolver;

    public FormularioBuscarTurno(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceTurno = new ServiceTurno();
        formularioTurno = new JPanel();
        formularioTurno.setLayout(new GridLayout(5, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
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
                    Turno turno = serviceTurno.consultar(id);
                    if (turno != null && turno.getFecha() != null && !turno.getFecha().isEmpty()) {
                        jTextFieldIdPaciente.setText(String.valueOf(turno.getIdPaciente()));
                        jTextFieldIdMedico.setText(String.valueOf(turno.getIdMedico()));
                        jTextFieldFecha.setText(turno.getFecha());
                        jTextFieldHora.setText(turno.getHora());
                        JOptionPane.showMessageDialog(null, "Turno encontrado");
                    } else {
                        jTextFieldIdPaciente.setText("");
                        jTextFieldIdMedico.setText("");
                        jTextFieldFecha.setText("");
                        jTextFieldHora.setText("");
                        JOptionPane.showMessageDialog(null, "No se encontró el turno");
                    }
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se encontró el turno");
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
        add(formularioTurno, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
