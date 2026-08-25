package modelo;

import interfaces.Operaciones;
import java.io.Serializable;

public class Cliente extends Persona implements Operaciones, Serializable {

    private int idCliente;
    private String correo;
    private String direccion;

    public Cliente() {
    }

    public Cliente(
            int idCliente,
            String nombre,
            String telefono,
            String correo,
            String direccion) {

        super(nombre, telefono);

        this.idCliente = idCliente;
        this.correo = correo;
        this.direccion = direccion;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado");
    }

    @Override
    public void modificar() {
        System.out.println("Cliente modificado");
    }

    @Override
    public void eliminar() {
        System.out.println("Cliente eliminado");
    }

    @Override
    public void consultar() {
        System.out.println("Consulta de cliente");
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}