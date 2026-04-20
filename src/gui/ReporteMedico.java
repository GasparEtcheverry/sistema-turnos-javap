package gui;

import Service.ServiceMedico;
import Service.ServiceException;
import entidades.Medico;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ReporteMedico extends JPanel {
    private PanelManager panelManager;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;

    public ReporteMedico(PanelManager panelManager) {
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
        contenido.addColumn("Nombre");
        contenido.addColumn("Apellido");
        contenido.addColumn("DNI");
        contenido.addColumn("Matricula");
        contenido.addColumn("Valor Consulta");

        ServiceMedico service = new ServiceMedico();
        try {
            List<Medico> medicos = service.consultarTodos();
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
            JOptionPane.showMessageDialog(null, "Error");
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
