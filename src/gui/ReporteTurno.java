package gui;

import Service.ServiceTurno;
import Service.ServiceException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ReporteTurno extends JPanel {
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;

    public ReporteTurno(PanelManager panelManager) {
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

        contenido.addColumn("ID");
        contenido.addColumn("Paciente Nombre");
        contenido.addColumn("Paciente Apellido");
        contenido.addColumn("Medico Nombre");
        contenido.addColumn("Medico Apellido");
        contenido.addColumn("Fecha");
        contenido.addColumn("Hora");

        ServiceTurno service = new ServiceTurno();
        try {
            List<String[]> turnos = service.consultarTodosConNombres();
            for (String[] turno : turnos) {
                contenido.addRow(turno);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton jButtonVolver = new JButton("Volver");
        panelBotones.add(jButtonVolver);

        jButtonVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(1);
            }
        });

        add(panelBotones, BorderLayout.SOUTH);
    }
}
