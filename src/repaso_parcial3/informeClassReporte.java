/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repaso_parcial3;

/**
 *
 * @author angel
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class informeClassReporte extends JFrame {

    private JTextArea areaInforme;
    private JButton btnGenerar;

    public informeClassReporte() {
        setTitle("Informe Sencillo");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Área de texto donde se muestra el informe
        areaInforme = new JTextArea();
        areaInforme.setEditable(false);
        areaInforme.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(areaInforme);
        panel.add(scroll, BorderLayout.CENTER);

        // Botón para generar informe
        btnGenerar = new JButton("Generar Informe");
        panel.add(btnGenerar, BorderLayout.SOUTH);

        // Acción del botón
        btnGenerar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generarInforme();
            }
        });

        add(panel);
    }

    // Método que genera el informe
    private void generarInforme() {
        StringBuilder informe = new StringBuilder();

        informe.append("====== INFORME DE VENTAS ======\n");
        informe.append("Fecha: ")
               .append(java.time.LocalDate.now())
               .append("\n\n");

        informe.append("Producto\tCantidad\tPrecio\n");
        informe.append("----------------------------------------\n");
        informe.append("Manzanas\t5\t\t$10.000\n");
        informe.append("Peras\t\t3\t\t$7.500\n");
        informe.append("Bananas\t\t8\t\t$12.000\n\n");

        informe.append("Total de productos vendidos: 16\n");
        informe.append("Total recaudado: $29.500\n");
        informe.append("========================================\n");

        areaInforme.setText(informe.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new informeClassReporte().setVisible(true);
        });
    }
}

