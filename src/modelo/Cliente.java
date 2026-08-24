package modelo;

import interfaces.Operaciones;

public class Cliente extends Persona implements Operaciones {

    private int idCliente;
    private String correo;
    private String direccion;

    public Cliente() {
    }

    public Cliente(int idCliente, String correo, String direccion,
            String nombre, String apellidos, String telefono) {

        super(nombre, apellidos, telefono);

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

}