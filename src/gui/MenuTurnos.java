package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuTurnos extends JPanel {
    private PanelManager panelManager;

    JButton jButtonInsertar;
    JButton jButtonModificar;
    JButton jButtonEliminar;
    JButton jButtonBuscar;
    JButton jButtonLista;
    JButton jButtonRecaudacion;
    JButton jButtonVolver;

    public MenuTurnos(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarMenu();
    }

    public void armarMenu() {
        setLayout(new GridLayout(7, 1, 10, 10));

        jButtonInsertar = new JButton("Insertar turno");
        jButtonModificar = new JButton("Modificar turno");
        jButtonEliminar = new JButton("Eliminar turno");
        jButtonBuscar = new JButton("Buscar turno");
        jButtonLista = new JButton("Lista Turnos");
        jButtonRecaudacion = new JButton("Reporte Recaudación");
        jButtonVolver = new JButton("Atrás");

        add(jButtonInsertar);
        add(jButtonModificar);
        add(jButtonEliminar);
        add(jButtonBuscar);
        add(jButtonLista);
        add(jButtonRecaudacion);
        add(jButtonVolver);

        jButtonInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(110);
            }
        });

        jButtonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(120);
            }
        });

        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(130);
            }
        });

        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(140);
            }
        });

        jButtonLista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(150);
            }
        });

        jButtonRecaudacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(160);
            }
        });

        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(1);
            }
        });
    }
}