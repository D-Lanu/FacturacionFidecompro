package modelo;

import java.util.ArrayList;
import java.util.Date;

public class Factura {

    private int numeroFactura;
    private Date fecha;
    private Cliente cliente;
    private ArrayList<DetalleFactura> detalles;
    private double subtotal;
    private double impuesto;
    private double total;

    public Factura() {
        detalles = new ArrayList<>();
        fecha = new Date();
    }

    public Factura(int numeroFactura, Cliente cliente) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        this.fecha = new Date();
    }

    public void agregarDetalle(DetalleFactura detalle) {
        detalles.add(detalle);
    }

    public void calcularTotal() {
        subtotal = 0;

        for (DetalleFactura d : detalles) {
            subtotal += d.calcularSubtotal();
        }

        impuesto = subtotal * 0.13;
        total = subtotal + impuesto;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<DetalleFactura> getDetalles() {
        return detalles;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public double getTotal() {
        return total;
    }
}