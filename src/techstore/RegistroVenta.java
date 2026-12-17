/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;
import java.util.Date;

public class RegistroVenta {
   private Date fecha;
    private String nombre;   
    private int cantidad;    
    private double total;    

    public RegistroVenta(String nombre, int cantidad, double total) {
        this.fecha = new Date();
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.total = total;
    }

   
    public Date getFecha() 
    { return fecha; }
    
    public String getNombre() 
    { return nombre; }
    
    public int getCantidad()
    { return cantidad; }
    
    public double getTotal() 
    { return total; }
}
