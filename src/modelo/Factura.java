package modelo;

import java.io.Serializable;
import java.sql.Date;
import java.util.ArrayList;

public class Factura implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numeroFactura;
    private Date fecha;
    private int idCliente;
    private String nombreCliente;

    private double subtotal;
    private double impuesto;
    private double total;

    private ArrayList<DetalleFactura> detalles;

    public Factura() {

        detalles =
                new ArrayList<>();
    }

    public Factura(
            int numeroFactura,
            Date fecha,
            int idCliente,
            String nombreCliente) {

        this.numeroFactura = numeroFactura;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;

        detalles =
                new ArrayList<>();
    }

    public void agregarDetalle(
            DetalleFactura detalle) {

        detalles.add(
                detalle
        );

        calcularTotal();
    }

    public void calcularTotal() {

        subtotal = 0;

        for (DetalleFactura detalle
                : detalles) {

            subtotal +=
                    detalle.getSubtotal();
        }

        /*
         * Para el proyecto utilizaremos
         * un impuesto del 13%.
         */
        impuesto =
                subtotal * 0.13;

        total =
                subtotal + impuesto;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(
            int numeroFactura) {

        this.numeroFactura =
                numeroFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(
            int idCliente) {

        this.idCliente =
                idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(
            String nombreCliente) {

        this.nombreCliente =
                nombreCliente;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(
            double subtotal) {

        this.subtotal =
                subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(
            double impuesto) {

        this.impuesto =
                impuesto;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(
            double total) {

        this.total =
                total;
    }

    public ArrayList<DetalleFactura>
            getDetalles() {

        return detalles;
    }

    public void setDetalles(
            ArrayList<DetalleFactura> detalles) {

        this.detalles =
                detalles;

        calcularTotal();
    }
}