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
import modelo.Cliente;

public class Clientes extends javax.swing.JFrame {

    public Clientes() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Clientes");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("GESTIÓN DE CLIENTES");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(320, 20, 300, 40);
        panel.add(titulo);

        // NOMBRE
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 100, 100, 25);
        panel.add(lblNombre);

        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(150, 100, 220, 25);
        panel.add(txtNombre);

        // TELÉFONO
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(420, 100, 100, 25);
        panel.add(lblTelefono);

        JTextField txtTelefono = new JTextField();
        txtTelefono.setBounds(520, 100, 220, 25);
        panel.add(txtTelefono);

        // CORREO
        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(50, 140, 100, 25);
        panel.add(lblCorreo);

        JTextField txtCorreo = new JTextField();
        txtCorreo.setBounds(150, 140, 220, 25);
        panel.add(txtCorreo);

        // DIRECCIÓN
        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(420, 140, 100, 25);
        panel.add(lblDireccion);

        JTextField txtDireccion = new JTextField();
        txtDireccion.setBounds(520, 140, 300, 25);
        panel.add(txtDireccion);

        // TABLA
        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Nombre",
                    "Teléfono",
                    "Correo",
                    "Dirección"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabla = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(50, 280, 830, 220);
        panel.add(scroll);

        // ID del cliente seleccionado
        final int[] idSeleccionado = {-1};

        // BOTONES
        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(170, 200, 120, 35);
        panel.add(btnRegistrar);

        JButton btnModificar = new JButton("Modificar");
        btnModificar.setBounds(310, 200, 120, 35);
        panel.add(btnModificar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(450, 200, 120, 35);
        panel.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(590, 200, 120, 35);
        panel.add(btnLimpiar);

        // REGISTRAR
        btnRegistrar.addActionListener(e -> {

            if (!validarCampos(
                    txtNombre,
                    txtTelefono,
                    txtCorreo,
                    txtDireccion)) {

                return;
            }

            Cliente cliente = new Cliente(
                    0,
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtCorreo.getText().trim(),
                    txtDireccion.getText().trim()
            );

            boolean resultado = enviarCliente(
                    "REGISTRAR_CLIENTE",
                    cliente
            );

            if (resultado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente registrado correctamente."
                );

                limpiarCampos(
                        txtNombre,
                        txtTelefono,
                        txtCorreo,
                        txtDireccion
                );

                idSeleccionado[0] = -1;

                cargarClientes(modeloTabla);
            }
        });

        // MODIFICAR
        btnModificar.addActionListener(e -> {

            if (idSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un cliente de la tabla."
                );

                return;
            }

            if (!validarCampos(
                    txtNombre,
                    txtTelefono,
                    txtCorreo,
                    txtDireccion)) {

                return;
            }

            Cliente cliente = new Cliente(
                    idSeleccionado[0],
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtCorreo.getText().trim(),
                    txtDireccion.getText().trim()
            );

            boolean resultado = enviarCliente(
                    "MODIFICAR_CLIENTE",
                    cliente
            );

            if (resultado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente modificado correctamente."
                );

                limpiarCampos(
                        txtNombre,
                        txtTelefono,
                        txtCorreo,
                        txtDireccion
                );

                idSeleccionado[0] = -1;

                tabla.clearSelection();

                cargarClientes(modeloTabla);
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {

            if (idSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un cliente de la tabla."
                );

                return;
            }

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea eliminar este cliente?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(
                        idSeleccionado[0]
                );

                boolean resultado = enviarCliente(
                        "ELIMINAR_CLIENTE",
                        cliente
                );

                if (resultado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Cliente eliminado correctamente."
                    );

                    limpiarCampos(
                            txtNombre,
                            txtTelefono,
                            txtCorreo,
                            txtDireccion
                    );

                    idSeleccionado[0] = -1;

                    tabla.clearSelection();

                    cargarClientes(modeloTabla);
                }
            }
        });

        // LIMPIAR
        btnLimpiar.addActionListener(e -> {

            limpiarCampos(
                    txtNombre,
                    txtTelefono,
                    txtCorreo,
                    txtDireccion
            );

            idSeleccionado[0] = -1;

            tabla.clearSelection();
        });

        // SELECCIONAR FILA
        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow() != -1) {

                int fila = tabla.getSelectedRow();

                idSeleccionado[0] = Integer.parseInt(
                        modeloTabla
                                .getValueAt(fila, 0)
                                .toString()
                );

                txtNombre.setText(
                        modeloTabla
                                .getValueAt(fila, 1)
                                .toString()
                );

                txtTelefono.setText(
                        modeloTabla
                                .getValueAt(fila, 2)
                                .toString()
                );

                txtCorreo.setText(
                        modeloTabla
                                .getValueAt(fila, 3)
                                .toString()
                );

                txtDireccion.setText(
                        modeloTabla
                                .getValueAt(fila, 4)
                                .toString()
                );
            }
        });

        add(panel);

        cargarClientes(modeloTabla);
    }

    private boolean validarCampos(
            JTextField txtNombre,
            JTextField txtTelefono,
            JTextField txtCorreo,
            JTextField txtDireccion) {

        if (txtNombre.getText().trim().isEmpty()
                || txtTelefono.getText().trim().isEmpty()
                || txtCorreo.getText().trim().isEmpty()
                || txtDireccion.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los campos."
            );

            return false;
        }

        return true;
    }

    private boolean enviarCliente(
            String operacion,
            Cliente cliente) {

        try {

            Socket socket = new Socket(
                    "localhost",
                    5000
            );

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socket.getOutputStream()
                    );

            salida.writeObject(operacion);
            salida.writeObject(cliente);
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

    private void cargarClientes(
            DefaultTableModel modeloTabla) {

        try {

            Socket socket = new Socket(
                    "localhost",
                    5000
            );

            ObjectOutputStream salida =
                    new ObjectOutputStream(
                            socket.getOutputStream()
                    );

            salida.writeObject(
                    "CONSULTAR_CLIENTES"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            ArrayList<Cliente> clientes =
                    (ArrayList<Cliente>)
                    entrada.readObject();

            modeloTabla.setRowCount(0);

            for (Cliente cliente : clientes) {

                modeloTabla.addRow(
                        new Object[]{
                            cliente.getIdCliente(),
                            cliente.getNombre(),
                            cliente.getTelefono(),
                            cliente.getCorreo(),
                            cliente.getDireccion()
                        }
                );
            }

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            System.out.println(
                    "No fue posible cargar los clientes: "
                    + ex.getMessage()
            );
        }
    }

    private void limpiarCampos(
            JTextField txtNombre,
            JTextField txtTelefono,
            JTextField txtCorreo,
            JTextField txtDireccion) {

        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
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
            java.util.logging.Logger.getLogger(Clientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Clientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Clientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Clientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Clientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
