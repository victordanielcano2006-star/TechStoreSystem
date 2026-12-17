/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;

/**
 *
 * @author Lian
 */
public class Hardware extends Producto {
    private int mesesGarantia;

    public Hardware(int id, String nombre, double precioBase, int mesesGarantia, int cantidad) {
        super(id, nombre, precioBase,cantidad); // Llama al constructor del Padre
        this.mesesGarantia = mesesGarantia;
    }

    // Implementación del polimorfismo
    @Override
    public double calcularPrecioFinal() {
        // Al hardware se le suma un 19% de IVA (ejemplo)
        return this.precioBase * 1.19;
    }
    
    public int getMesesGarantia() 
    { return mesesGarantia; }
}
