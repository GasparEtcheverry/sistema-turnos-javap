package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu extends JPanel {
    private PanelManager panelManager;

    JButton jButtonPacientes;
    JButton jButtonMedicos;
    JButton jButtonTurnos;

    public Menu(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarMenu();
    }

    public void armarMenu() {
        setLayout(new GridLayout(3, 1, 10, 10));

        jButtonPacientes = new JButton("Pacientes");
        jButtonMedicos = new JButton("Médicos");
        jButtonTurnos = new JButton("Turnos");

        add(jButtonPacientes);
        add(jButtonMedicos);
        add(jButtonTurnos);

        jButtonPacientes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(100);
            }
        });

        jButtonMedicos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(200);
            }
        });

        jButtonTurnos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(300);
            }
        });
    }
}