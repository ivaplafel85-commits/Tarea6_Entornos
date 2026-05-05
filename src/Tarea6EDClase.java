/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Vay
 */
public class Tarea6EDClase {
    private static final double DESCUENTO_BASE = 0.95;
    private static final double DESCUENTO_CANTIDAD = 0.8;
    
    public void aplicarDescuento(double precioProducto, int numProductos){     double totalCuenta;
        procesarPrecioFinal(numProductos, precioProducto);

    }

    private void procesarPrecioFinal(int numProductos, double precioProducto) {
        double totalCuenta;
        if(numProductos>3)
            precioProducto-=5;
        if (numProductos!=0){
            totalCuenta = precioProducto*DESCUENTO_CANTIDAD;
            System.out.println("El total a pagar es:"+totalCuenta);
            System.out.println("Enviado");
        }else {
            totalCuenta = precioProducto*DESCUENTO_BASE;
            System.out.println("El total a pagar es:"+totalCuenta);
            System.out.println("Enviado");
        }
    }
    // Versión 2: Añadiendo un mensaje de confirmación extra
    System.out.println("Proceso de descuento finalizado con éxito.");
} 
