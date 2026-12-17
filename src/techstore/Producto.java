/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;

/**
 *
 * @author Lian
 */
// Clase abstracta: No se pueden crear objetos directos de ella, solo de sus hijos.
public abstract class Producto {
    protected int id;
    protected String nombre;
    protected double precioBase;
    protected int cantidad;

   public Producto(int id, String nombre, double precioBase, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
    }

    // Método abstracto: Obliga a las clases hijas a tener su propia versión (Polimorfismo)
    public abstract double calcularPrecioFinal();

    // Getters básicos
    public String getNombre() 
    { return nombre; }
    
    public int getId() 
    { return id; }
    
    public double getPrecioBase() 
    { return precioBase; }
    
    // Métodos para el Stock
    public int getCantidad()
    { return cantidad; }
    
    public void setCantidad(int cantidad)
    { this.cantidad = cantidad; }

  
    // Para mostrar información en consola o listas fácilmente
    @Override
    public String toString() {
        return id + " - " + nombre + " ($" + calcularPrecioFinal() + ")";
    }
}
