package gui;

import entidades.Medico;
import Service.ServiceMedico;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioInsertarMedico extends JPanel {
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

    JButton jButtonGuardar;
    JButton jButtonVolver;

    public FormularioInsertarMedico(PanelManager panel) {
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

        JPanel panelBotones = new JPanel();

        jButtonGuardar = new JButton("Guardar");
        jButtonVolver = new JButton("Volver al menú");

        panelBotones.add(jButtonGuardar);
        panelBotones.add(jButtonVolver);

        jButtonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Medico medico = new Medico();
                    medico.setId(Integer.parseInt(jTextFieldId.getText()));
                    medico.setNombre(jTextFieldNombre.getText());
                    medico.setApellido(jTextFieldApellido.getText());
                    medico.setDni(jTextFieldDni.getText());
                    medico.setMatricula(jTextFieldMatricula.getText());
                    medico.setValorConsulta(Double.parseDouble(jTextFieldValor.getText()));

                    serviceMedico.insertar(medico);
                    JOptionPane.showMessageDialog(null, "Médico insertado correctamente");
                    jTextFieldId.setText("");
                    jTextFieldNombre.setText("");
                    jTextFieldApellido.setText("");
                    jTextFieldDni.setText("");
                    jTextFieldMatricula.setText("");
                    jTextFieldValor.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error: ID debe ser número entero y Valor Consulta debe ser número decimal", "Error de formato", JOptionPane.ERROR_MESSAGE);
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "Error al guardar médico: " + s.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
