package modelo;

import interfaces.Operaciones;
import java.io.Serializable;

public class Producto implements Operaciones, Serializable {

    private static final long serialVersionUID = 1L;

    private int idProducto;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidadStock;

    public Producto() {
    }

    public Producto(
            int idProducto,
            String nombre,
            String categoria,
            double precio,
            int cantidadStock) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    @Override
    public void registrar() {
        System.out.println("Producto registrado");
    }

    @Override
    public void modificar() {
        System.out.println("Producto modificado");
    }

    @Override
    public void eliminar() {
        System.out.println("Producto eliminado");
    }

    @Override
    public void consultar() {
        System.out.println("Consulta de producto");
    }
}