public class Producto {
    private String nombre;
    private double precio;
    private int cantidadStock;

    public Producto(String nombre, double precio, int cantidadStock) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    public double calcularDescuento(double porcentajeDescuento) {
        double descuento = precio * (porcentajeDescuento / 100);
        double precioFinal = precio - descuento;

        System.out.println("Precio original: $" + precio);
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%");
        System.out.println("Precio final: $" + precioFinal);

        return precioFinal;
    }

    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock disponible: " + cantidadStock);
    }

    public void actualizarStock(int cantidad) {
        this.cantidadStock += cantidad;

        if (this.cantidadStock < 0) {
            this.cantidadStock = 0;
            System.out.println("No hay suficiente stock disponible.");
        }
    }
}
