public class Tarea6EDClase {

    private static final double DESCUENTO_BASE = 0.95;
    private static final double DESCUENTO_CANTIDAD = 0.8;

    public void aplicarDescuento(double precioProducto, int numProductos) {
        // Llamamos al método que procesa la lógica
        procesarPrecioFinal(numProductos, precioProducto);
    }

    private void procesarPrecioFinal(int numProductos, double precioProducto) {
        double totalCuenta;
        
        if (numProductos > 3) {
            precioProducto -= 5;
        }

        if (numProductos != 0) {
            totalCuenta = precioProducto * DESCUENTO_CANTIDAD;
        } else {
            totalCuenta = precioProducto * DESCUENTO_BASE;
        }

        // Imprimimos los resultados (agrupados para evitar repetir código)
        System.out.println("El total a pagar es: " + totalCuenta);
        System.out.println("Enviado");
        
        // Versión 2: Ahora sí está dentro del método y no dará error
        System.out.println("Proceso de descuento finalizado con éxito.");
    }
}