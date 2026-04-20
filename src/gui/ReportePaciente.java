package gui;

import Service.ServicePaciente;
import Service.ServiceException;
import entidades.Paciente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ReportePaciente extends JPanel {
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;

    public ReportePaciente(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarTablaReporte();
    }

    public void armarTablaReporte() {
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
        //columnas
        contenido.addColumn("ID");
        contenido.addColumn("Nombre");
        contenido.addColumn("Apellido");
        contenido.addColumn("DNI");

        ServicePaciente service = new ServicePaciente();
        try {
            List<Paciente> pacientes = service.consultarTodos();
            for (Paciente paciente : pacientes) {
                Object[] fila = new Object[4];
                fila[0] = paciente.getId();
                fila[1] = paciente.getNombre();
                fila[2] = paciente.getApellido();
                fila[3] = paciente.getDni();
                contenido.addRow(fila);
            }
        }
        catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error");
        }
        add(scrollPane, BorderLayout.CENTER);

    // declaramos este boton para volver atras
        JPanel panelBotones = new JPanel();
        JButton jButtonVolver = new JButton("Volver");
        panelBotones.add(jButtonVolver);

        jButtonVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                panelManager.mostrar(1);
            }
        });

        add(panelBotones, BorderLayout.SOUTH);
    }
}