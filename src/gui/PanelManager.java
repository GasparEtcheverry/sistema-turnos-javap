package gui;

import javax.swing.*;
import java.awt.*;

public class PanelManager {
    private Menu menu;
    private MenuPacientes menuPacientes;
    private MenuMedicos menuMedicos;
    private MenuTurnos menuTurnos;

    private FormularioInsertar formularioInsertarPaciente;
    private FormularioModificar formularioModificarPaciente;
    private FormularioEliminar formularioEliminarPaciente;
    private FormularioBuscar formularioBuscarPaciente;
    private ReportePaciente reportePaciente;

    private FormularioInsertarMedico formularioInsertarMedico;
    private FormularioModificarMedico formularioModificarMedico;
    private FormularioEliminarMedico formularioEliminarMedico;
    private FormularioBuscarMedico formularioBuscarMedico;
    private ReporteMedico reporteMedico;

    private FormularioInsertarTurno formularioInsertarTurno;
    private FormularioModificarTurno formularioModificarTurno;
    private FormularioEliminarTurno formularioEliminarTurno;
    private FormularioBuscarTurno formularioBuscarTurno;
    private ReporteTurno reporteTurno;
    private FormularioReporteRecaudacion formularioReporteRecaudacion;

    JFrame jFrame;

    public PanelManager(int tipo) {
        jFrame = new JFrame();
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        if (tipo == 1)
            menu = new Menu(this);
        mostrar(menu);
    }

    public void mostrar(JPanel panel) {
        jFrame.getContentPane().removeAll();
        jFrame.getContentPane().add(BorderLayout.CENTER, panel);
        jFrame.getContentPane().validate();
        jFrame.getContentPane().repaint();
        jFrame.show();
        jFrame.pack();
    }

    public void mostrar(int codigoPantalla) {
        // Menú Principal
        if (codigoPantalla == 1) {
            if (menu == null)
                menu = new Menu(this);
            mostrar(menu);
        }

        // Submenú Pacientes
        if (codigoPantalla == 100) {
            menuPacientes = new MenuPacientes(this);
            mostrar(menuPacientes);
        }

        // Submenú Médicos
        if (codigoPantalla == 200) {
            menuMedicos = new MenuMedicos(this);
            mostrar(menuMedicos);
        }

        // Submenú Turnos
        if (codigoPantalla == 300) {
            menuTurnos = new MenuTurnos(this);
            mostrar(menuTurnos);
        }

        // PACIENTE
        if (codigoPantalla == 2) {
            reportePaciente = new ReportePaciente(this);
            mostrar(reportePaciente);
        }
        if (codigoPantalla == 10) {
            formularioInsertarPaciente = new FormularioInsertar(this);
            mostrar(formularioInsertarPaciente);
        }
        if (codigoPantalla == 20) {
            formularioModificarPaciente = new FormularioModificar(this);
            mostrar(formularioModificarPaciente);
        }
        if (codigoPantalla == 30) {
            formularioEliminarPaciente = new FormularioEliminar(this);
            mostrar(formularioEliminarPaciente);
        }
        if (codigoPantalla == 40) {
            formularioBuscarPaciente = new FormularioBuscar(this);
            mostrar(formularioBuscarPaciente);
        }

        // MÉDICO
        if (codigoPantalla == 50) {
            formularioInsertarMedico = new FormularioInsertarMedico(this);
            mostrar(formularioInsertarMedico);
        }
        if (codigoPantalla == 60) {
            formularioModificarMedico = new FormularioModificarMedico(this);
            mostrar(formularioModificarMedico);
        }
        if (codigoPantalla == 70) {
            formularioEliminarMedico = new FormularioEliminarMedico(this);
            mostrar(formularioEliminarMedico);
        }
        if (codigoPantalla == 80) {
            formularioBuscarMedico = new FormularioBuscarMedico(this);
            mostrar(formularioBuscarMedico);
        }
        if (codigoPantalla == 90) {
            reporteMedico = new ReporteMedico(this);
            mostrar(reporteMedico);
        }

        // TURNO
        if (codigoPantalla == 110) {
            formularioInsertarTurno = new FormularioInsertarTurno(this);
            mostrar(formularioInsertarTurno);
        }
        if (codigoPantalla == 120) {
            formularioModificarTurno = new FormularioModificarTurno(this);
            mostrar(formularioModificarTurno);
        }
        if (codigoPantalla == 130) {
            formularioEliminarTurno = new FormularioEliminarTurno(this);
            mostrar(formularioEliminarTurno);
        }
        if (codigoPantalla == 140) {
            formularioBuscarTurno = new FormularioBuscarTurno(this);
            mostrar(formularioBuscarTurno);
        }
        if (codigoPantalla == 150) {
            reporteTurno = new ReporteTurno(this);
            mostrar(reporteTurno);
        }
        if (codigoPantalla == 160) {
            formularioReporteRecaudacion = new FormularioReporteRecaudacion(this);
            mostrar(formularioReporteRecaudacion);
        }
    }
}