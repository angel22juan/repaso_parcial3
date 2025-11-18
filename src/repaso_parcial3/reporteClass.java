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
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class reporteClass extends JFrame {
    private JTextArea areaInforme;
    private JButton btnGenerar;

    public reporteClass () {
        setTitle("Informe Sencillo");
        setSize(1000, 400);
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
        informe.append("===== INFORME FITOSANITARIO =====\n");
        informe.append("Fecha: ").append(java.time.LocalDate.now()).append("\n\n");

        informe.append("Plantas revisadas\tPlantas afectadas\tFecha\t\tNivel alerta\tNombre lote\tTecnico");
        informe.append("-----------------------------------\n");
        informe.append("\t73\t\t\t12\t\t23/11/2022\tModerado\tSan Juanito\tPedro Pascal\n");
        informe.append("\t53\t\t\t4\t\t04/11/2025\tMuy bajo\tSan Jeronimo\tSuperman\n");
        informe.append("\t23\t\t\t5\t\t12/03/2020\tMuy bajo\tSan Angel\tPeter Parker\n");

        areaInforme.setText(informe.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new reporteClass().setVisible(true);
        });
    }
}
