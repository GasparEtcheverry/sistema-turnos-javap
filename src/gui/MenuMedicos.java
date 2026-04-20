package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuMedicos extends JPanel {
    private PanelManager panelManager;

    JButton jButtonInsertar;
    JButton jButtonModificar;
    JButton jButtonEliminar;
    JButton jButtonBuscar;
    JButton jButtonLista;
    JButton jButtonVolver;

    public MenuMedicos(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarMenu();
    }

    public void armarMenu() {
        setLayout(new GridLayout(6, 1, 10, 10));

        jButtonInsertar = new JButton("Insertar médico");
        jButtonModificar = new JButton("Modificar médico");
        jButtonEliminar = new JButton("Eliminar médico");
        jButtonBuscar = new JButton("Buscar médico");
        jButtonLista = new JButton("Lista Médicos");
        jButtonVolver = new JButton("Atrás");

        add(jButtonInsertar);
        add(jButtonModificar);
        add(jButtonEliminar);
        add(jButtonBuscar);
        add(jButtonLista);
        add(jButtonVolver);

        jButtonInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(50);
            }
        });

        jButtonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(60);
            }
        });

        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(70);
            }
        });

        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(80);
            }
        });

        jButtonLista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(90);
            }
        });

        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(1); // Volver al menú principal
            }
        });
    }
}
