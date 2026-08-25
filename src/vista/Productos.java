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
import modelo.Producto;
import modelo.Usuario;

public class Productos extends javax.swing.JFrame {
    
    private Usuario usuarioActual;

    public Productos() {
        crearInterfaz();
    }
    
    public Productos(Usuario usuario) {
        this.usuarioActual = usuario;
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Productos");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("GESTIÓN DE PRODUCTOS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(300, 20, 350, 40);
        panel.add(titulo);

        // NOMBRE
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 100, 100, 25);
        panel.add(lblNombre);

        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(150, 100, 220, 25);
        panel.add(txtNombre);

        // CATEGORÍA
        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(420, 100, 100, 25);
        panel.add(lblCategoria);

        JTextField txtCategoria = new JTextField();
        txtCategoria.setBounds(520, 100, 220, 25);
        panel.add(txtCategoria);

        // PRECIO
        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(50, 140, 100, 25);
        panel.add(lblPrecio);

        JTextField txtPrecio = new JTextField();
        txtPrecio.setBounds(150, 140, 220, 25);
        panel.add(txtPrecio);

        // CANTIDAD
        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(420, 140, 100, 25);
        panel.add(lblCantidad);

        JTextField txtCantidad = new JTextField();
        txtCantidad.setBounds(520, 140, 220, 25);
        panel.add(txtCantidad);

        // TABLA
        DefaultTableModel modeloTabla = new DefaultTableModel(
                new Object[]{
                    "Código",
                    "Nombre",
                    "Categoría",
                    "Precio",
                    "Cantidad"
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

        // Código interno seleccionado
        final int[] codigoSeleccionado = {-1};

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
        
        /*
        * PERMISOS SEGÚN ROL
        */
       if (usuarioActual != null
               && usuarioActual.getRol().equalsIgnoreCase("Normal")) {

           btnModificar.setEnabled(false);
           btnEliminar.setEnabled(false);
       }

        // REGISTRAR
        btnRegistrar.addActionListener(e -> {

            if (!validarCampos(
                    txtNombre,
                    txtCategoria,
                    txtPrecio,
                    txtCantidad)) {

                return;
            }

            try {

                double precio = Double.parseDouble(
                        txtPrecio.getText().trim()
                );

                int cantidad = Integer.parseInt(
                        txtCantidad.getText().trim()
                );

                Producto producto = new Producto(
                        0,
                        txtNombre.getText().trim(),
                        txtCategoria.getText().trim(),
                        precio,
                        cantidad
                );

                boolean resultado = enviarProducto(
                        "REGISTRAR_PRODUCTO",
                        producto
                );

                if (resultado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Producto registrado correctamente."
                    );

                    limpiarCampos(
                            txtNombre,
                            txtCategoria,
                            txtPrecio,
                            txtCantidad
                    );

                    codigoSeleccionado[0] = -1;

                    cargarProductos(modeloTabla);
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Precio y cantidad deben contener valores numéricos."
                );
            }
        });

        // MODIFICAR
        btnModificar.addActionListener(e -> {

            if (codigoSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un producto de la tabla."
                );

                return;
            }

            if (!validarCampos(
                    txtNombre,
                    txtCategoria,
                    txtPrecio,
                    txtCantidad)) {

                return;
            }

            try {

                double precio = Double.parseDouble(
                        txtPrecio.getText().trim()
                );

                int cantidad = Integer.parseInt(
                        txtCantidad.getText().trim()
                );

                Producto producto = new Producto(
                        codigoSeleccionado[0],
                        txtNombre.getText().trim(),
                        txtCategoria.getText().trim(),
                        precio,
                        cantidad
                );

                boolean resultado = enviarProducto(
                        "MODIFICAR_PRODUCTO",
                        producto
                );

                if (resultado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Producto modificado correctamente."
                    );

                    limpiarCampos(
                            txtNombre,
                            txtCategoria,
                            txtPrecio,
                            txtCantidad
                    );

                    codigoSeleccionado[0] = -1;

                    tabla.clearSelection();

                    cargarProductos(modeloTabla);
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Precio y cantidad deben contener valores numéricos."
                );
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {

            if (codigoSeleccionado[0] == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un producto de la tabla."
                );

                return;
            }

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea eliminar este producto?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                Producto producto = new Producto();

                producto.setIdProducto(
                        codigoSeleccionado[0]
                );

                boolean resultado = enviarProducto(
                        "ELIMINAR_PRODUCTO",
                        producto
                );

                if (resultado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Producto eliminado correctamente."
                    );

                    limpiarCampos(
                            txtNombre,
                            txtCategoria,
                            txtPrecio,
                            txtCantidad
                    );

                    codigoSeleccionado[0] = -1;

                    tabla.clearSelection();

                    cargarProductos(modeloTabla);
                }
            }
        });

        // LIMPIAR
        btnLimpiar.addActionListener(e -> {

            limpiarCampos(
                    txtNombre,
                    txtCategoria,
                    txtPrecio,
                    txtCantidad
            );

            codigoSeleccionado[0] = -1;

            tabla.clearSelection();
        });

        // SELECCIONAR FILA
        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow() != -1) {

                int fila = tabla.getSelectedRow();

                codigoSeleccionado[0] = Integer.parseInt(
                        modeloTabla.getValueAt(fila, 0).toString()
                );

                txtNombre.setText(
                        modeloTabla.getValueAt(fila, 1).toString()
                );

                txtCategoria.setText(
                        modeloTabla.getValueAt(fila, 2).toString()
                );

                txtPrecio.setText(
                        modeloTabla.getValueAt(fila, 3).toString()
                );

                txtCantidad.setText(
                        modeloTabla.getValueAt(fila, 4).toString()
                );
            }
        });

        add(panel);

        // Cargar productos al abrir la ventana
        cargarProductos(modeloTabla);
    }

    private boolean validarCampos(
            JTextField txtNombre,
            JTextField txtCategoria,
            JTextField txtPrecio,
            JTextField txtCantidad) {

        if (txtNombre.getText().trim().isEmpty()
                || txtCategoria.getText().trim().isEmpty()
                || txtPrecio.getText().trim().isEmpty()
                || txtCantidad.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los campos."
            );

            return false;
        }

        return true;
    }

    private boolean enviarProducto(
            String operacion,
            Producto producto) {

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
            salida.writeObject(producto);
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

    private void cargarProductos(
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
                    "CONSULTAR_PRODUCTOS"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            ArrayList<Producto> productos =
                    (ArrayList<Producto>)
                    entrada.readObject();

            modeloTabla.setRowCount(0);

            for (Producto producto : productos) {

                modeloTabla.addRow(
                        new Object[]{
                            producto.getIdProducto(),
                            producto.getNombre(),
                            producto.getCategoria(),
                            producto.getPrecio(),
                            producto.getCantidadStock()
                        }
                );
            }

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            System.out.println(
                    "No fue posible cargar los productos: "
                    + ex.getMessage()
            );
        }
    }

    private void limpiarCampos(
            JTextField txtNombre,
            JTextField txtCategoria,
            JTextField txtPrecio,
            JTextField txtCantidad) {

        txtNombre.setText("");
        txtCategoria.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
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
            java.util.logging.Logger.getLogger(Productos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Productos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Productos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Productos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Productos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
