/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repaso_parcial3;

/**
 *
 * @author SALA-4
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class CrudFitosanitarioInformeDescarga extends JFrame {
    private JTextField txtNombre, txtTipo, txtDosis, txtFabricante;
    private JTable tabla;
    private DefaultTableModel modelo;
    private ArrayList<Fitosanitario> listaFitosanitarios;
    private final String ARCHIVO = "fitosanitarios.txt";

    public CrudFitosanitarioInformeDescarga() {
        setTitle("CRUD Fitosanitario con Informe");
        setSize(850, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        listaFitosanitarios = new ArrayList<>();
        cargarDesdeArchivo();

        // Panel superior (formulario)
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Fitosanitario"));

        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Tipo:"));
        txtTipo = new JTextField();
        panelForm.add(txtTipo);

        panelForm.add(new JLabel("Dosis (ml/l):"));
        txtDosis = new JTextField();
        panelForm.add(txtDosis);

        panelForm.add(new JLabel("Fabricante:"));
        txtFabricante = new JTextField();
        panelForm.add(txtFabricante);

        add(panelForm, BorderLayout.NORTH);

        // Panel central (tabla)
        modelo = new DefaultTableModel(new Object[]{"Nombre", "Tipo", "Dosis", "Fabricante"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Panel inferior (botones)
        JPanel panelBotones = new JPanel();

        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnVisualizar = new JButton("Visualizar Informe");
        JButton btnDescargar = new JButton("Descargar Informe");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVisualizar);
        panelBotones.add(btnDescargar);

        add(panelBotones, BorderLayout.SOUTH);

        // --- ACCIONES ---
        btnAgregar.addActionListener(e -> agregarFitosanitario());
        btnActualizar.addActionListener(e -> actualizarFitosanitario());
        btnEliminar.addActionListener(e -> eliminarFitosanitario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnVisualizar.addActionListener(e -> visualizarInforme());
        btnDescargar.addActionListener(e -> descargarInforme());

        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtNombre.setText(modelo.getValueAt(fila, 0).toString());
                    txtTipo.setText(modelo.getValueAt(fila, 1).toString());
                    txtDosis.setText(modelo.getValueAt(fila, 2).toString());
                    txtFabricante.setText(modelo.getValueAt(fila, 3).toString());
                }
            }
        });

        mostrarEnTabla();
    }

    // --- MÉTODOS CRUD ---
    private void agregarFitosanitario() {
        String nombre = txtNombre.getText();
        String tipo = txtTipo.getText();
        String dosis = txtDosis.getText();
        String fabricante = txtFabricante.getText();

        if (nombre.isEmpty() || tipo.isEmpty() || dosis.isEmpty() || fabricante.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.");
            return;
        }

        Fitosanitario f = new Fitosanitario(nombre, tipo, dosis, fabricante);
        listaFitosanitarios.add(f);
        guardarEnArchivo();
        mostrarEnTabla();
        limpiarCampos();
    }

    private void actualizarFitosanitario() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro para actualizar.");
            return;
        }

        Fitosanitario f = listaFitosanitarios.get(fila);
        f.setNombre(txtNombre.getText());
        f.setTipo(txtTipo.getText());
        f.setDosis(txtDosis.getText());
        f.setFabricante(txtFabricante.getText());

        guardarEnArchivo();
        mostrarEnTabla();
        limpiarCampos();
    }

    private void eliminarFitosanitario() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro para eliminar.");
            return;
        }

        listaFitosanitarios.remove(fila);
        guardarEnArchivo();
        mostrarEnTabla();
        limpiarCampos();
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtTipo.setText("");
        txtDosis.setText("");
        txtFabricante.setText("");
        tabla.clearSelection();
    }

    // --- ARCHIVO TXT ---
    private void guardarEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Fitosanitario f : listaFitosanitarios) {
                bw.write(f.getNombre() + ";" + f.getTipo() + ";" + f.getDosis() + ";" + f.getFabricante());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar en archivo: " + e.getMessage());
        }
    }

    private void cargarDesdeArchivo() {
        listaFitosanitarios.clear();
        File file = new File(ARCHIVO);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 4) {
                    listaFitosanitarios.add(new Fitosanitario(partes[0], partes[1], partes[2], partes[3]));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer archivo: " + e.getMessage());
        }
    }

    private void mostrarEnTabla() {
        modelo.setRowCount(0);
        for (Fitosanitario f : listaFitosanitarios) {
            modelo.addRow(new Object[]{f.getNombre(), f.getTipo(), f.getDosis(), f.getFabricante()});
        }
    }

    // --- INFORME ---
    private String generarTextoInforme() {
        StringBuilder informe = new StringBuilder();
        informe.append("========== INFORME DE FITOSANITARIOS ==========\n");
        informe.append("Fecha: ").append(java.time.LocalDate.now()).append("\n\n");
        informe.append(String.format("%-20s %-15s %-10s %-20s\n", "Nombre", "Tipo", "Dosis", "Fabricante"));
        informe.append("-------------------------------------------------------------\n");

        for (Fitosanitario f : listaFitosanitarios) {
            informe.append(String.format("%-20s %-15s %-10s %-20s\n",
                    f.getNombre(), f.getTipo(), f.getDosis(), f.getFabricante()));
        }

        informe.append("=============================================================\n");
        return informe.toString();
    }

    private void visualizarInforme() {
        if (listaFitosanitarios.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para generar el informe.");
            return;
        }

        JTextArea areaInforme = new JTextArea(generarTextoInforme());
        areaInforme.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaInforme);
        scrollPane.setPreferredSize(new Dimension(600, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Informe de Fitosanitarios", JOptionPane.INFORMATION_MESSAGE);
    }

    private void descargarInforme() {
        if (listaFitosanitarios.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay datos para descargar.");
            return;
        }

        String informe = generarTextoInforme();
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Informe");
        fileChooser.setSelectedFile(new File("informe_fitosanitarios.txt"));

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                bw.write(informe);
                JOptionPane.showMessageDialog(this, "Informe guardado correctamente en:\n" + archivo.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error al guardar el informe: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrudFitosanitarioInformeDescarga().setVisible(true));
    }
}

// Clase auxiliar
class Fitosanitario {
    private String nombre;
    private String tipo;
    private String dosis;
    private String fabricante;

    public Fitosanitario(String nombre, String tipo, String dosis, String fabricante) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.dosis = dosis;
        this.fabricante = fabricante;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
}
