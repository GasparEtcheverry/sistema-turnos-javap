package gui;

import entidades.Medico;
import Service.ServiceMedico;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioBuscarMedico extends JPanel {
    ServiceMedico serviceMedico;
    PanelManager panel;
    JPanel formularioMedico;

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

    JButton jButtonBuscar;
    JButton jButtonVolver;

    public FormularioBuscarMedico(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceMedico = new ServiceMedico();
        formularioMedico = new JPanel();
        formularioMedico.setLayout(new GridLayout(6, 2));

        jLabelId = new JLabel("ID");
        jTextFieldId = new JTextField(20);
        formularioMedico.add(jLabelId);
        formularioMedico.add(jTextFieldId);

        jLabelNombre = new JLabel("Nombre");
        jTextFieldNombre = new JTextField(20);
        jTextFieldNombre.setEditable(false);
        formularioMedico.add(jLabelNombre);
        formularioMedico.add(jTextFieldNombre);

        jLabelApellido = new JLabel("Apellido");
        jTextFieldApellido = new JTextField(20);
        jTextFieldApellido.setEditable(false);
        formularioMedico.add(jLabelApellido);
        formularioMedico.add(jTextFieldApellido);

        jLabelDni = new JLabel("DNI");
        jTextFieldDni = new JTextField(20);
        jTextFieldDni.setEditable(false);
        formularioMedico.add(jLabelDni);
        formularioMedico.add(jTextFieldDni);

        jLabelMatricula = new JLabel("Matricula");
        jTextFieldMatricula = new JTextField(20);
        jTextFieldMatricula.setEditable(false);
        formularioMedico.add(jLabelMatricula);
        formularioMedico.add(jTextFieldMatricula);

        jLabelValor = new JLabel("Valor Consulta");
        jTextFieldValor = new JTextField(20);
        jTextFieldValor.setEditable(false);
        formularioMedico.add(jLabelValor);
        formularioMedico.add(jTextFieldValor);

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
                    Medico medico = serviceMedico.consultar(id);
                    if (medico != null && medico.getNombre() != null && !medico.getNombre().isEmpty()) {
                        jTextFieldNombre.setText(medico.getNombre());
                        jTextFieldApellido.setText(medico.getApellido());
                        jTextFieldDni.setText(medico.getDni());
                        jTextFieldMatricula.setText(medico.getMatricula());
                        jTextFieldValor.setText(String.valueOf(medico.getValorConsulta()));
                        JOptionPane.showMessageDialog(null, "Médico encontrado");
                    } else {
                        jTextFieldNombre.setText("");
                        jTextFieldApellido.setText("");
                        jTextFieldDni.setText("");
                        jTextFieldMatricula.setText("");
                        jTextFieldValor.setText("");
                        JOptionPane.showMessageDialog(null, "No se encontró el médico");
                    }
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "No se encontró el médico");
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
        add(formularioMedico, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}
