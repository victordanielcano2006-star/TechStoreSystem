/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;

/**
 *
 * @author Lian
 */
public class Software extends Producto {
    private boolean esLicenciaEducativa;

    public Software(int id,int cantidad, String nombre, double precioBase, boolean esLicenciaEducativa) {
        super(id, nombre, precioBase, cantidad);
        this.esLicenciaEducativa = esLicenciaEducativa;
    }

    // Implementación del polimorfismo
    @Override
    public double calcularPrecioFinal() {
        if (esLicenciaEducativa) {
            return this.precioBase * 0.50; // 50% de descuento
        } else {
            return this.precioBase; // Precio normal
        }
    }
    
    public String getTipoLicencia() {
        return esLicenciaEducativa ? "Educativa" : "Comercial";
    }
}
