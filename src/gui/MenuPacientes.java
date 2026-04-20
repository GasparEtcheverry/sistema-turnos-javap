package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPacientes extends JPanel {
    private PanelManager panelManager;

    JButton jButtonInsertar;
    JButton jButtonModificar;
    JButton jButtonEliminar;
    JButton jButtonBuscar;
    JButton jButtonLista;
    JButton jButtonVolver;

    public MenuPacientes(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarMenu();
    }

    public void armarMenu() {
        setLayout(new GridLayout(6, 1, 10, 10));

        jButtonInsertar = new JButton("Insertar paciente");
        jButtonModificar = new JButton("Modificar paciente");
        jButtonEliminar = new JButton("Eliminar paciente");
        jButtonBuscar = new JButton("Buscar paciente");
        jButtonLista = new JButton("Lista Pacientes");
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
                panelManager.mostrar(10);
            }
        });

        jButtonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(20);
            }
        });

        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(30);
            }
        });

        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(40);
            }
        });

        jButtonLista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(2);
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
