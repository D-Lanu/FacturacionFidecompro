package modelo;

public class DetalleFactura {

    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    public DetalleFactura() {
    }

    public DetalleFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }
   
    public void validarStock() throws util.StockInsuficienteException {

    if (cantidad > producto.getCantidadStock()) {
        throw new util.StockInsuficienteException(
                "No hay suficiente stock del producto " + producto.getNombre());
    }

}
}