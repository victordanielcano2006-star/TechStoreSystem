/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package techstore;

/**
 *
 * @author Lian
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // 1. CARGAR DATOS INICIALES
        // Llamamos al método estático que creamos en GestionTienda
        // para que al abrir el programa ya existan algunos productos y ventas.
        GestionTienda.cargarDatosPrueba(); 

        // 2. MEJORAR EL DISEÑO VISUAL 
        // se vea actual bacano.
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        // 3. INICIAR LA VENTANA DE LOGIN
        // Usamos invokeLater para asegurar que la interfaz gráfica fluya suavemente
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Aquí creamos y mostramos la primera ventana
                new LoginFrame().setVisible(true);
            }
        });
        
        System.out.println("Sistema TechStore iniciado correctamente...");
    
    }
    
}
