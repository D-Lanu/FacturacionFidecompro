package vista;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Usuario;

public class Usuarios extends javax.swing.JFrame {

    public Usuarios() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Usuarios");
        setSize(900, 570);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(
                javax.swing.JFrame.DISPOSE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("GESTIÓN DE USUARIOS");
        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );
        titulo.setBounds(300, 20, 320, 40);
        panel.add(titulo);

        // USUARIO
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 100, 100, 25);
        panel.add(lblUsuario);

        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 100, 220, 25);
        panel.add(txtUsuario);

        // CONTRASEÑA
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(420, 100, 100, 25);
        panel.add(lblContrasena);

        JPasswordField txtContrasena =
                new JPasswordField();

        txtContrasena.setBounds(
                520, 100, 220, 25
        );
        panel.add(txtContrasena);

        // ROL
        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(50, 140, 100, 25);
        panel.add(lblRol);

        JComboBox<String> cmbRol =
                new JComboBox<>(
                        new String[]{
                            "Administrador",
                            "Normal"
                        }
                );

        cmbRol.setBounds(
                150, 140, 220, 25
        );
        panel.add(cmbRol);

        /*
         * TABLA
         */
        DefaultTableModel modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                            "ID",
                            "Usuario",
                            "Rol"
                        },
                        0
                ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        JTable tabla = new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBounds(
                50, 280, 790, 200
        );

        panel.add(scroll);

        /*
         * ID SELECCIONADO
         */
        final int[] idSeleccionado = {-1};

        /*
         * BOTONES
         */
        JButton btnRegistrar =
                new JButton("Registrar");

        btnRegistrar.setBounds(
                170, 200, 120, 35
        );
        panel.add(btnRegistrar);

        JButton btnModificar =
                new JButton("Modificar");

        btnModificar.setBounds(
                310, 200, 120, 35
        );
        panel.add(btnModificar);

        JButton btnEliminar =
                new JButton("Eliminar");

        btnEliminar.setBounds(
                450, 200, 120, 35
        );
        panel.add(btnEliminar);

        JButton btnLimpiar =
                new JButton("Limpiar");

        btnLimpiar.setBounds(
                590, 200, 120, 35
        );
        panel.add(btnLimpiar);

        /*
         * REGISTRAR
         */
        btnRegistrar.addActionListener(e -> {

            if (!validarCampos(
                    txtUsuario,
                    txtContrasena)) {

                return;
            }

            Usuario usuario = new Usuario(
                    0,
                    txtUsuario.getText().trim(),
                    new String(
                            txtContrasena.getPassword()
                    ),
                    cmbRol.getSelectedItem()
                            .toString()
            );

            boolean resultado =
                    enviarUsuario(
                            "REGISTRAR_USUARIO",
                            usuario
                    );

            if (resultado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario registrado correctamente."
                );

                limpiarCampos(
                        txtUsuario,
                        txtContrasena,
                        cmbRol
                );

                idSeleccionado[0] = -1;

                cargarUsuarios(modeloTabla);
            }
        });

        /*
         * MODIFICAR
         */
        btnModificar.addActionListener(e -> {

            if (idSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un usuario de la tabla."
                );

                return;
            }

            if (!validarCampos(
                    txtUsuario,
                    txtContrasena)) {

                return;
            }

            Usuario usuario = new Usuario(
                    idSeleccionado[0],
                    txtUsuario.getText().trim(),
                    new String(
                            txtContrasena.getPassword()
                    ),
                    cmbRol.getSelectedItem()
                            .toString()
            );

            boolean resultado =
                    enviarUsuario(
                            "MODIFICAR_USUARIO",
                            usuario
                    );

            if (resultado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario modificado correctamente."
                );

                limpiarCampos(
                        txtUsuario,
                        txtContrasena,
                        cmbRol
                );

                idSeleccionado[0] = -1;

                tabla.clearSelection();

                cargarUsuarios(modeloTabla);
            }
        });

        /*
         * ELIMINAR
         */
        btnEliminar.addActionListener(e -> {

            if (idSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un usuario de la tabla."
                );

                return;
            }

            int respuesta =
                    JOptionPane.showConfirmDialog(
                            this,
                            "¿Desea eliminar este usuario?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION
                    );

            if (respuesta
                    == JOptionPane.YES_OPTION) {

                Usuario usuario =
                        new Usuario();

                usuario.setIdUsuario(
                        idSeleccionado[0]
                );

                boolean resultado =
                        enviarUsuario(
                                "ELIMINAR_USUARIO",
                                usuario
                        );

                if (resultado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Usuario eliminado correctamente."
                    );

                    limpiarCampos(
                            txtUsuario,
                            txtContrasena,
                            cmbRol
                    );

                    idSeleccionado[0] = -1;

                    tabla.clearSelection();

                    cargarUsuarios(modeloTabla);
                }
            }
        });

        /*
         * LIMPIAR
         */
        btnLimpiar.addActionListener(e -> {

            limpiarCampos(
                    txtUsuario,
                    txtContrasena,
                    cmbRol
            );

            idSeleccionado[0] = -1;

            tabla.clearSelection();
        });

        /*
         * SELECCIONAR USUARIO
         */
        tabla.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow()
                    != -1) {

                int fila =
                        tabla.getSelectedRow();

                idSeleccionado[0] =
                        Integer.parseInt(
                                modeloTabla
                                        .getValueAt(
                                                fila, 0
                                        )
                                        .toString()
                        );

                txtUsuario.setText(
                        modeloTabla
                                .getValueAt(
                                        fila, 1
                                )
                                .toString()
                );

                cmbRol.setSelectedItem(
                        modeloTabla
                                .getValueAt(
                                        fila, 2
                                )
                                .toString()
                );

                /*
                 * La contraseña no se muestra
                 * en la tabla por seguridad.
                 */
                txtContrasena.setText("");
            }
        });

        add(panel);

        /*
         * CARGAR AL ABRIR
         */
        cargarUsuarios(modeloTabla);
    }

    private boolean validarCampos(
            JTextField txtUsuario,
            JPasswordField txtContrasena) {

        if (txtUsuario
                .getText()
                .trim()
                .isEmpty()
                || txtContrasena
                        .getPassword()
                        .length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar usuario y contraseña."
            );

            return false;
        }

        return true;
    }

    private boolean enviarUsuario(
            String operacion,
            Usuario usuario) {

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

            salida.writeObject(operacion);
            salida.writeObject(usuario);
            salida.flush();

            salida.close();
            socket.close();

            return true;

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo conectar con el servidor.\n"
                    + "Verifique que el servidor esté iniciado."
            );

            return false;
        }
    }

    private void cargarUsuarios(
            DefaultTableModel modeloTabla) {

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

            salida.writeObject(
                    "CONSULTAR_USUARIOS"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            ArrayList<Usuario> usuarios =
                    (ArrayList<Usuario>)
                    entrada.readObject();

            modeloTabla.setRowCount(0);

            for (Usuario usuario : usuarios) {

                modeloTabla.addRow(
                        new Object[]{
                            usuario.getIdUsuario(),
                            usuario.getNombreUsuario(),
                            usuario.getRol()
                        }
                );
            }

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            System.out.println(
                    "No fue posible cargar los usuarios: "
                    + ex.getMessage()
            );
        }
    }

    private void limpiarCampos(
            JTextField txtUsuario,
            JPasswordField txtContrasena,
            JComboBox<String> cmbRol) {

        txtUsuario.setText("");
        txtContrasena.setText("");
        cmbRol.setSelectedIndex(0);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Usuarios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Usuarios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
