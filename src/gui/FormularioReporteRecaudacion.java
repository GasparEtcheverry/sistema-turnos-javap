package gui;

import entidades.Medico;
import Service.ServiceMedico;
import Service.ServiceTurno;
import Service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioReporteRecaudacion extends JPanel {
    ServiceTurno serviceTurno;
    ServiceMedico serviceMedico;
    PanelManager panel;
    JPanel formularioReporte;

    JLabel jLabelIdMedico;
    JLabel jLabelFechaDesde;
    JLabel jLabelFechaHasta;
    JLabel jLabelResultado;

    JTextField jTextFieldIdMedico;
    JTextField jTextFieldFechaDesde;
    JTextField jTextFieldFechaHasta;
    JTextArea jTextAreaResultado;

    JButton jButtonConsultar;
    JButton jButtonVolver;

    public FormularioReporteRecaudacion(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceTurno = new ServiceTurno();
        serviceMedico = new ServiceMedico();

        formularioReporte = new JPanel();
        formularioReporte.setLayout(new GridLayout(4, 2));

        jLabelIdMedico = new JLabel("ID Medico");
        jTextFieldIdMedico = new JTextField(20);
        formularioReporte.add(jLabelIdMedico);
        formularioReporte.add(jTextFieldIdMedico);

        jLabelFechaDesde = new JLabel("Fecha Desde (YYYY-MM-DD)");
        jTextFieldFechaDesde = new JTextField(20);
        formularioReporte.add(jLabelFechaDesde);
        formularioReporte.add(jTextFieldFechaDesde);

        jLabelFechaHasta = new JLabel("Fecha Hasta (YYYY-MM-DD)");
        jTextFieldFechaHasta = new JTextField(20);
        formularioReporte.add(jLabelFechaHasta);
        formularioReporte.add(jTextFieldFechaHasta);

        jLabelResultado = new JLabel("Resultado:");
        jTextAreaResultado = new JTextArea(5, 20);
        jTextAreaResultado.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(jTextAreaResultado);
        formularioReporte.add(jLabelResultado);
        formularioReporte.add(scrollPane);

        JPanel panelBotones = new JPanel();

        jButtonConsultar = new JButton("Consultar");
        jButtonVolver = new JButton("Atrás");

        panelBotones.add(jButtonConsultar);
        panelBotones.add(jButtonVolver);

        jButtonConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int idMedico = Integer.parseInt(jTextFieldIdMedico.getText());
                    String fechaDesde = jTextFieldFechaDesde.getText();
                    String fechaHasta = jTextFieldFechaHasta.getText();

                    // Obtener médico
                    Medico medico = serviceMedico.consultar(idMedico);
                    if (medico == null || medico.getNombre() == null || medico.getNombre().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No se encontró el médico");
                        return;
                    }

                    // Contar turnos
                    int cantidadTurnos = serviceTurno.contarTurnosMedicoEntreFechas(idMedico, fechaDesde, fechaHasta);

                    // Calcular recaudación
                    double recaudacion = cantidadTurnos * medico.getValorConsulta();

                    // Mostrar resultado
                    String resultado = "Médico: " + medico.getNombre() + " " + medico.getApellido() + "\n" +
                            "Cantidad de turnos: " + cantidadTurnos + "\n" +
                            "Valor por consulta: $" + medico.getValorConsulta() + "\n" +
                            "Recaudación total: $" + recaudacion;

                    jTextAreaResultado.setText(resultado);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "El ID del médico debe ser un número");
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, "Error: " + s.getMessage());
                }
            }
        });

        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(300);
            }
        });

        setLayout(new BorderLayout());
        add(formularioReporte, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }
}