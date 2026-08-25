package vista;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import javax.swing.*;
import modelo.Usuario;

public class Login extends JFrame {

    public Login() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Inicio de Sesión");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("INICIO DE SESIÓN");
        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );
        titulo.setBounds(
                140,
                30,
                250,
                40
        );
        panel.add(titulo);

        // USUARIO
        JLabel lblUsuario =
                new JLabel("Usuario:");

        lblUsuario.setBounds(
                80,
                110,
                100,
                25
        );

        panel.add(lblUsuario);

        JTextField txtUsuario =
                new JTextField();

        txtUsuario.setBounds(
                180,
                110,
                220,
                25
        );

        panel.add(txtUsuario);

        // CONTRASEÑA
        JLabel lblContrasena =
                new JLabel("Contraseña:");

        lblContrasena.setBounds(
                80,
                155,
                100,
                25
        );

        panel.add(lblContrasena);

        JPasswordField txtContrasena =
                new JPasswordField();

        txtContrasena.setBounds(
                180,
                155,
                220,
                25
        );

        panel.add(txtContrasena);

        // BOTÓN INGRESAR
        JButton btnIngresar =
                new JButton("Ingresar");

        btnIngresar.setBounds(
                180,
                215,
                120,
                35
        );

        panel.add(btnIngresar);

        btnIngresar.addActionListener(e -> {

            String nombreUsuario =
                    txtUsuario
                            .getText()
                            .trim();

            String contrasena =
                    new String(
                            txtContrasena
                                    .getPassword()
                    );

            if (nombreUsuario.isEmpty()
                    || contrasena.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar usuario y contraseña."
                );

                return;
            }

            Usuario usuario =
                    iniciarSesion(
                            nombreUsuario,
                            contrasena
                    );

            if (usuario != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido "
                        + usuario.getNombreUsuario()
                );

                /*
                 * Más adelante modificaremos
                 * MenuPrincipal para recibir
                 * este usuario y aplicar permisos.
                 */
                new MenuPrincipal(usuario)
                        .setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos."
                );
            }
        });

        add(panel);
    }

    private Usuario iniciarSesion(
            String nombreUsuario,
            String contrasena) {

        try {

            Socket socket =
                    new Socket(
                            "localhost",
                            5000
                    );

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socket.getOutputStream()
                    );

            /*
             * Indicamos al servidor
             * que queremos iniciar sesión.
             */
            salida.writeObject(
                    "INICIAR_SESION"
            );

            /*
             * Enviamos usuario y contraseña.
             */
            salida.writeObject(
                    nombreUsuario
            );

            salida.writeObject(
                    contrasena
            );

            salida.flush();

            /*
             * Esperamos la respuesta
             * del servidor.
             */
            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            Usuario usuario =
                    (Usuario)
                    entrada.readObject();

            entrada.close();
            salida.close();
            socket.close();

            return usuario;

        } catch (IOException
                | ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo conectar con el servidor.\n"
                    + "Verifique que el servidor esté iniciado."
            );

            return null;
        }
    }

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(
                new Runnable() {

                    @Override
                    public void run() {

                        new Login()
                                .setVisible(true);
                    }
                }
        );
    }
}