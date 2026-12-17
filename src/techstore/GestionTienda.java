/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;
import java.util.ArrayList;

/**
 *
 * @author Lian
 */
public class GestionTienda {
    
    // 1. CONSTANTES
    public static final String[] CATEGORIAS = {"Hardware", "Software"};
    
    // 2. LISTAS (MEMORIA) - IMPORTANTE: "static" para que no se borren
    private static ArrayList<Producto> inventario = new ArrayList<>();
    private static ArrayList<RegistroVenta> historialVentas = new ArrayList<>(); // <--- ESTA ES LA CLAVE
    private static double[][] ventasPorMes = new double[2][12];

    // 3. MÉTODOS DE PRODUCTOS
    public static void agregarProducto(Producto p) { inventario.add(p); }
    public static ArrayList<Producto> getInventario() { return inventario; }

    // 4. MÉTODOS DE BUSQUEDA
    public static Producto buscarProducto(int idBuscado) {
        for (Producto p : inventario) {
            if (p.getId() == idBuscado) 
                return p;
        }
        return null;
    }

    // 5. MÉTODOS DE VENTAS (HISTORIAL)
    // Este método es el que usa el botón VENDER
    public static void agregarAlHistorial(RegistroVenta venta) {
        historialVentas.add(venta);
    }
    
    // Este método es el que usa el REPORTEFRAME
    public static ArrayList<RegistroVenta> getHistorial() {
        return historialVentas;
    }

    // 6. MÉTODOS DE MATRIZ
    public static void registrarVenta(int tipo, int mes, double monto) {
        if (mes >= 0 && mes < 12) ventasPorMes[tipo][mes] += monto;
    }
    public static double[][] getReporteVentas() 
    { return ventasPorMes; }
    
    // 7. DATOS DE PRUEBA (Para que no salga vacío al arrancar)
    public static void cargarDatosPrueba() {
        // Productos
        agregarProducto(new Hardware(101, "Laptop Gamer", 3000000, 10, 24)); 
        
        agregarProducto(new Hardware(102, "Mouse RGB", 50000, 20, 6)); 
        
        // Ventas Antiguas (Para llenar la matriz)
        registrarVenta(0, 0, 3000000); 
        registrarVenta(1, 2, 150000);  

        // Ventas Antiguas (Para llenar el HISTORIAL - Pestaña 1)
        historialVentas.add(new RegistroVenta("Laptop Gamer", 1, 3000000));
        historialVentas.add(new RegistroVenta("Antivirus Pro ", 1, 150000));
    }
}
