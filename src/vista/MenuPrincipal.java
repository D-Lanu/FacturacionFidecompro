package vista;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import javax.swing.*;
import modelo.Usuario;

public class MenuPrincipal extends javax.swing.JFrame {

    private Usuario usuarioActual;

    public MenuPrincipal() {
        crearInterfaz();
    }

    public MenuPrincipal(Usuario usuario) {
        this.usuarioActual = usuario;
        crearInterfaz();
    }

    private void crearInterfaz() {

        setDefaultCloseOperation(
                javax.swing.WindowConstants.EXIT_ON_CLOSE
        );

        setTitle(
                "Fidecompro - Menú Principal"
        );

        setSize(
                1100,
                650
        );

        setLocationRelativeTo(
                null
        );

        JPanel principal =
                new JPanel();

        principal.setLayout(
                null
        );

        principal.setBackground(
                Color.WHITE
        );

        /*
         * MENÚ LATERAL
         */
        JPanel menu =
                new JPanel();

        menu.setBackground(
                new Color(
                        5,
                        45,
                        90
                )
        );

        menu.setBounds(
                0,
                0,
                180,
                650
        );

        menu.setLayout(
                null
        );

        JLabel logo =
                new JLabel(
                        "FIDECOMPRO"
                );

        logo.setForeground(
                Color.WHITE
        );

        logo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        logo.setBounds(
                20,
                30,
                140,
                30
        );

        menu.add(
                logo
        );

        String[] opciones = {
            "Inicio",
            "Clientes",
            "Productos",
            "Facturación",
            "Inventario",
            "Reportes",
            "Usuarios"
        };

        int y = 90;

        for (String op : opciones) {

            JButton btn =
                    new JButton(
                            op
                    );

            /*
             * USUARIO NORMAL
             * NO PUEDE ADMINISTRAR USUARIOS
             */
            if (usuarioActual != null
                    && usuarioActual
                            .getRol()
                            .equalsIgnoreCase(
                                    "Normal"
                            )
                    && op.equals(
                            "Usuarios"
                    )) {

                btn.setEnabled(
                        false
                );
            }

            btn.setBounds(
                    10,
                    y,
                    160,
                    40
            );

            btn.setBackground(
                    new Color(
                            5,
                            45,
                            90
                    )
            );

            btn.setForeground(
                    Color.WHITE
            );

            btn.setFocusPainted(
                    false
            );

            btn.addActionListener(
                    e -> {

                switch (op) {

                    case "Clientes":

                        new Clientes()
                                .setVisible(
                                        true
                                );

                        break;

                    case "Productos":

                        new Productos(
                                usuarioActual
                        ).setVisible(
                                true
                        );

                        break;

                    case "Facturación":

                        new Facturacion()
                                .setVisible(
                                        true
                                );

                        break;

                    case "Inventario":

                        new Inventario()
                                .setVisible(
                                        true
                                );

                        break;

                    case "Reportes":

                        new Reportes()
                                .setVisible(
                                        true
                                );

                        break;

                    case "Usuarios":

                        new Usuarios()
                                .setVisible(
                                        true
                                );

                        break;

                    default:
                        break;
                }
            });

            menu.add(
                    btn
            );

            y += 45;
        }

        /*
         * CERRAR SESIÓN
         */
        JButton cerrar =
                new JButton(
                        "Cerrar Sesión"
                );

        cerrar.setBounds(
                10,
                570,
                160,
                40
        );

        cerrar.addActionListener(
                e -> {

            new Login()
                    .setVisible(
                            true
                    );

            dispose();
        });

        menu.add(
                cerrar
        );

        principal.add(
                menu
        );

        /*
         * TÍTULO
         */
        JLabel titulo =
                new JLabel(
                        "INICIO"
                );

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        titulo.setBounds(
                230,
                40,
                200,
                40
        );

        principal.add(
                titulo
        );

        /*
         * USUARIO Y ROL
         */
        if (usuarioActual != null) {

            JLabel lblUsuario =
                    new JLabel(
                            "Usuario: "
                            + usuarioActual
                                    .getNombreUsuario()
                            + " | Rol: "
                            + usuarioActual
                                    .getRol()
                    );

            lblUsuario.setFont(
                    new Font(
                            "Arial",
                            Font.PLAIN,
                            14
                    )
            );

            lblUsuario.setBounds(
                    700,
                    45,
                    330,
                    30
            );

            principal.add(
                    lblUsuario
            );
        }

        /*
         * BIENVENIDA
         */
        JLabel bienvenida =
                new JLabel(
                        "Bienvenido al Sistema de Facturación Fidecompro"
                );

        bienvenida.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        bienvenida.setBounds(
                280,
                120,
                600,
                35
        );

        principal.add(
                bienvenida
        );

        JLabel mensaje =
                new JLabel(
                        "Resumen general del sistema"
                );

        mensaje.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        mensaje.setBounds(
                430,
                160,
                300,
                30
        );

        principal.add(
                mensaje
        );

        /*
         * TARJETAS DE RESUMEN
         */
        JLabel lblClientes =
                crearResumen(
                        "Clientes registrados",
                        "0",
                        250,
                        240
                );

        JLabel lblUsuarios =
                crearResumen(
                        "Usuarios registrados",
                        "0",
                        600,
                        240
                );

        JLabel lblProductos =
                crearResumen(
                        "Productos registrados",
                        "0",
                        250,
                        360
                );

        JLabel lblFacturas =
                crearResumen(
                        "Facturas generadas",
                        "0",
                        600,
                        360
                );

        principal.add(
                lblClientes.getParent()
        );

        principal.add(
                lblUsuarios.getParent()
        );

        principal.add(
                lblProductos.getParent()
        );

        principal.add(
                lblFacturas.getParent()
        );

        /*
         * NOTA
         */
        JLabel nota =
                new JLabel(
                        "Utilice el menú lateral para acceder a las diferentes funciones del sistema."
                );

        nota.setFont(
                new Font(
                        "Arial",
                        Font.ITALIC,
                        14
                )
        );

        nota.setBounds(
                300,
                520,
                600,
                30
        );

        principal.add(
                nota
        );

        add(
                principal
        );

        /*
         * CARGAR LOS DATOS REALES
         */
        cargarResumen(
                lblClientes,
                lblUsuarios,
                lblProductos,
                lblFacturas
        );
    }

    /*
     * CREAR TARJETA DE RESUMEN
     */
    private JLabel crearResumen(
            String titulo,
            String valor,
            int x,
            int y) {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                null
        );

        panel.setBackground(
                Color.WHITE
        );

        panel.setBorder(
                BorderFactory
                        .createLineBorder(
                                Color.LIGHT_GRAY
                        )
        );

        panel.setBounds(
                x,
                y,
                280,
                90
        );

        JLabel lblTitulo =
                new JLabel(
                        titulo
                );

        lblTitulo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        lblTitulo.setBounds(
                20,
                15,
                220,
                20
        );

        panel.add(
                lblTitulo
        );

        JLabel lblValor =
                new JLabel(
                        valor
                );

        lblValor.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        lblValor.setBounds(
                20,
                45,
                200,
                30
        );

        panel.add(
                lblValor
        );

        return lblValor;
    }

    /*
     * CONSULTAR RESUMEN
     */
    private void cargarResumen(
            JLabel lblClientes,
            JLabel lblUsuarios,
            JLabel lblProductos,
            JLabel lblFacturas) {

        try {

            Socket socket =
                    new Socket(
                            "localhost",
                            5000
                    );

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socket
                                    .getOutputStream()
                    );

            salida.writeObject(
                    "CONSULTAR_RESUMEN"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket
                                    .getInputStream()
                    );

            int cantidadClientes =
                    (Integer)
                    entrada.readObject();

            int cantidadUsuarios =
                    (Integer)
                    entrada.readObject();

            int cantidadProductos =
                    (Integer)
                    entrada.readObject();

            int cantidadFacturas =
                    (Integer)
                    entrada.readObject();

            lblClientes.setText(
                    String.valueOf(
                            cantidadClientes
                    )
            );

            lblUsuarios.setText(
                    String.valueOf(
                            cantidadUsuarios
                    )
            );

            lblProductos.setText(
                    String.valueOf(
                            cantidadProductos
                    )
            );

            lblFacturas.setText(
                    String.valueOf(
                            cantidadFacturas
                    )
            );

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            System.out.println(
                    "No fue posible cargar el resumen: "
                    + ex.getMessage()
            );
        }
    }

    public static void main(
            String args[]) {

        MenuPrincipal ventana =
                new MenuPrincipal();

        ventana.setVisible(
                true
        );
    }
}