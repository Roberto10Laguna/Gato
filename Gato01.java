/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Roberto I. Laguna
 */
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Gato01 extends JFrame implements ActionListener {

    JButton botones[] = new JButton[9];
    boolean turnoX = true;
    Font fuente = new Font("Arial", 1, 50);
    JButton btnReiniciar;
    JPanel panelJuego, panelOpciones;

    public Gato01() {
        setSize(400, 400);
        setTitle("Juego Gato");
        setDefaultCloseOperation(3);

        panelJuego = new JPanel(new GridLayout(3, 3));
        panelOpciones = new JPanel();

        for (int i = 0; i < botones.length; i++) {
            botones[i] = new JButton("");
            botones[i].setFont(fuente);
            botones[i].addActionListener(this);
            panelJuego.add(botones[i]);
        }

        btnReiniciar = new JButton("Reiniciar Juego");

        btnReiniciar.addActionListener(e -> reiniciarJuego());

        panelOpciones.add(btnReiniciar);
        add(panelJuego, BorderLayout.CENTER);
        add(panelOpciones, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        String letra;

        if (turnoX) {
            letra = "X";
            turnoX = false;
        } else {
            letra = "O";
            turnoX = true;
        }

        for (int i = 0; i < botones.length; i++) {
            if (e.getSource() == botones[i]) {
                botones[i].setText(letra);
                botones[i].setEnabled(false);
            }
        }

        verificarGanador();
    }

    // 🔥 MÉTODO PARA VERIFICAR GANADOR
    public void verificarGanador() {

        int[][] combinaciones = {
            {0,1,2},{3,4,5},{6,7,8}, // filas
            {0,3,6},{1,4,7},{2,5,8}, // columnas
            {0,4,8},{2,4,6}          // diagonales
        };

        for (int[] combo : combinaciones) {
            String b1 = botones[combo[0]].getText();
            String b2 = botones[combo[1]].getText();
            String b3 = botones[combo[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                JOptionPane.showMessageDialog(null, "Ganó: " + b1);
                bloquearTablero();
                return;
            }
        }
    }

    // 🔒 Bloquear tablero cuando alguien gana
    public void bloquearTablero() {
        for (JButton b : botones) {
            b.setEnabled(false);
        }
    }

    // 🔄 Reiniciar juego
    public void reiniciarJuego() {
        for (int i = 0; i < botones.length; i++) {
            botones[i].setText("");
            botones[i].setEnabled(true);
        }
        turnoX = true;
    }

    public static void main(String[] args) {
        Gato01 g = new Gato01();
        g.setVisible(true);
    }
}
