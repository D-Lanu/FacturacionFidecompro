
package modelo;

public class Usuario extends Persona {
    private int idUsuario;
    private String usuario;
    private String contraseña;
    private String rol;

    public Usuario() {
    }

    public Usuario(int idUsuario, String usuario, String contraseña, String rol,
            String nombre, String apellidos, String telefono) {

        super(nombre, apellidos, telefono);

        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    // Generar Getters y Setters
}
