/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package techstore;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.text.SimpleDateFormat;

public class ReporteFrame extends javax.swing.JFrame {
JTabbedPane pestañas;

    public ReporteFrame() {
        setTitle("Centro de Reportes TechStore");
        setSize(900, 550); // Un poco más alto para que quepa el botón
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        
        // Llamamos a nuestro constructor personalizado
        initCustomComponents();
    }

    private void initCustomComponents() {
        // 1. Configurar el diseño general de la ventana
        this.getContentPane().setLayout(new BorderLayout());

        // 2. Crear las Pestañas (Igual que antes)
        pestañas = new JTabbedPane();
        pestañas.addTab("1. Historial de Ventas", crearPanelHistorial());
        pestañas.addTab("2. Stock Actual", crearPanelStock());
        pestañas.addTab("3. Matriz Anual (Dinero)", crearPanelMatriz());

        // 3. Agregar las pestañas al CENTRO
        this.getContentPane().add(pestañas, BorderLayout.CENTER);

        // 4.CREAR EL BOTÓN DE REGRESAR
        JPanel panelInferior = new JPanel(); // Un panel para que el botón no se vea gigante
        panelInferior.setLayout(new FlowLayout(FlowLayout.RIGHT)); // Alineado a la derecha
        
        JButton btnRegresar = new JButton("Regresar al Inventario");
        btnRegresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegresar.setBackground(new Color(220, 53, 69)); // Rojo suave
        btnRegresar.setForeground(Color.WHITE);
        
        // Acción del botón
        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Cierra esta ventana y regresa
            }
        });

        panelInferior.add(btnRegresar);

        // 5. Agregar el botón en la parte de ABAJO (SUR)
        this.getContentPane().add(panelInferior, BorderLayout.SOUTH);
    }

    //  MÉTODOS DE LAS TABLAS

    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columnas = {"Fecha y Hora Exacta", "Producto", "Cant", "Total ($)"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        JTable tabla = new JTable(modelo);
        
        // 1. Creamos el formateador de fechas
        // dd = día, MM = mes, yyyy = año, HH = hora(24h), mm = minutos, ss = segundos
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        ArrayList<RegistroVenta> lista = GestionTienda.getHistorial();
        
        if (lista != null) {
            for (RegistroVenta r : lista) {
                // 2. Convertimos la fecha a texto bonito
                String fechaBonita = sdf.format(r.getFecha());

                modelo.addRow(new Object[]{
                    fechaBonita,        // <--- Usamos la fecha formateada
                    r.getNombre(), 
                    r.getCantidad(), 
                    "$" + r.getTotal()
                });
            }
        }
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelStock() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columnas = {"ID", "Producto", "Stock", "Tipo"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        JTable tabla = new JTable(modelo);
        
        for (Producto p : GestionTienda.getInventario()) {
            String tipo = (p instanceof Hardware) ? "Hardware" : "Software";
            modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getCantidad(), tipo});
        }
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelMatriz() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columnas = {"Categoría", "Ene", "Feb", "Mar", "Abr", "May", "Jun", "Jul", "Ago", "Sep", "Oct", "Nov", "Dic"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        JTable tabla = new JTable(modelo);
        
        double[][] matriz = GestionTienda.getReporteVentas();
        String[] categorias = GestionTienda.CATEGORIAS;

        for (int i = 0; i < matriz.length; i++) {
            Object[] fila = new Object[13];
            fila[0] = categorias[i];
            for (int j = 0; j < matriz[i].length; j++) {
                fila[j + 1] = matriz[i][j];
            }
            modelo.addRow(fila);
        }
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 882, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 537, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ReporteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReporteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReporteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReporteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReporteFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
