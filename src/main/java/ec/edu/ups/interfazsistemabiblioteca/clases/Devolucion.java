/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.interfazsistemabiblioteca.clases;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author kevin and kevin
 */
public class Devolucion extends MouseAdapter {

    private Controllers con;

    public Devolucion(Controllers con) {
        this.con = con;
    }
    TextField txtCedula = new TextField();

    @Override
    public void mouseClicked(MouseEvent evento) {

        Frame ventana = new Frame("Registro de Prestamos");

        ventana.setSize(700, 500);
        ventana.setLayout(new BorderLayout());
        ventana.setBackground(Color.WHITE);

        Panel menu = new Panel(new GridLayout(6, 1, 5, 5));
        menu.setBackground(Color.LIGHT_GRAY);

        Button cerrar = new Button("Cerrar");

        menu.add(new Button("Registrar Libros"));
        menu.add(new Button("Registrar Usuario"));
        Button autor = new Button("Registrar Autor");
        autor.addMouseListener(new EsquemaRaton(con));
        menu.add(autor);
        Button pre = new Button("Prestamos");
        pre.addMouseListener(new PrestamosInterfaz(con));
        menu.add(pre);

        menu.add(cerrar);

        ventana.add(menu, BorderLayout.WEST);

        Panel panelTitulo = new Panel();

        Label titulo = new Label("Devoluciones");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        panelTitulo.add(titulo);

        ventana.add(panelTitulo, BorderLayout.NORTH);

        Panel panelForm = new Panel();
        panelForm.setLayout(new GridLayout(6, 1, 10, 10));

        Panel fila = new Panel();
        Label l1 = new Label("ingrese la cedula");
        Panel l2 = new Panel(new GridLayout(1, 2, 10, 10));

        Button guardar = new Button("Registrar");
        Button cerar = new Button("Cancelar");

        cerar.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {
                ventana.dispose();
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });

        fila.add(l1);
        fila.add(txtCedula);
     
        l2.add(guardar);
        l2.add(cerar);

        ventana.add(l2, BorderLayout.SOUTH);
        ventana.add(fila, BorderLayout.CENTER);

        guardar.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {

                Prestamo prestamo = con.buscarPrestamo(txtCedula.getText());
                if (prestamo != null) {
                    boolean existe = con.registrarDevolucion(prestamo);
                    if (existe) {
                        JOptionPane.showMessageDialog(null, "Devolucion Registrada");
                    } else {
                        JOptionPane.showMessageDialog(null, "Error");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Prestamo no econtrado");
                }

            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });

        ventana.setVisible(true);
    }

}
