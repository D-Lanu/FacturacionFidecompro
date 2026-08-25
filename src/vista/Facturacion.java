package vista;

import java.awt.Color;
import java.awt.Font;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.DetalleFactura;
import modelo.Factura;
import modelo.Producto;

public class Facturacion extends javax.swing.JFrame {

    public Facturacion() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Facturación");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(
                javax.swing.JFrame.DISPOSE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo =
                new JLabel("GESTIÓN DE FACTURACIÓN");

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titulo.setBounds(
                330,
                20,
                350,
                40
        );

        panel.add(titulo);

        /*
         * LISTAS QUE VIENEN DE LA BASE DE DATOS
         */
        ArrayList<Cliente> listaClientes =
                obtenerClientes();

        ArrayList<Producto> listaProductos =
                obtenerProductos();

        /*
         * DETALLES AGREGADOS A LA FACTURA
         */
        ArrayList<DetalleFactura> detalles =
                new ArrayList<>();

        /*
         * DATOS DE FACTURA
         */

        JLabel lblFactura =
                new JLabel("N° Factura:");

        lblFactura.setBounds(
                50,
                90,
                100,
                25
        );

        panel.add(lblFactura);

        JTextField txtFactura =
                new JTextField("Automático");

        txtFactura.setBounds(
                150,
                90,
                150,
                25
        );

        txtFactura.setEditable(false);

        panel.add(txtFactura);

        JLabel lblFecha =
                new JLabel("Fecha:");

        lblFecha.setBounds(
                350,
                90,
                100,
                25
        );

        panel.add(lblFecha);

        JTextField txtFecha =
                new JTextField(
                        LocalDate.now().toString()
                );

        txtFecha.setBounds(
                430,
                90,
                150,
                25
        );

        txtFecha.setEditable(false);

        panel.add(txtFecha);

        JLabel lblCliente =
                new JLabel("Cliente:");

        lblCliente.setBounds(
                620,
                90,
                100,
                25
        );

        panel.add(lblCliente);

        JComboBox<String> cmbCliente =
                new JComboBox<>();

        cmbCliente.setBounds(
                690,
                90,
                230,
                25
        );

        /*
         * CARGAR CLIENTES EN EL COMBO
         */
        for (Cliente cliente : listaClientes) {

            cmbCliente.addItem(
                    cliente.getNombre()
            );
        }

        panel.add(cmbCliente);

        /*
         * DETALLE DE PRODUCTOS
         */

        JLabel tituloProducto =
                new JLabel("Detalle de Productos");

        tituloProducto.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        tituloProducto.setBounds(
                50,
                150,
                250,
                30
        );

        panel.add(tituloProducto);

        JLabel lblProducto =
                new JLabel("Producto:");

        lblProducto.setBounds(
                50,
                200,
                100,
                25
        );

        panel.add(lblProducto);

        JComboBox<String> cmbProducto =
                new JComboBox<>();

        cmbProducto.setBounds(
                120,
                200,
                180,
                25
        );

        /*
         * CARGAR PRODUCTOS
         */
        for (Producto producto : listaProductos) {

            cmbProducto.addItem(
                    producto.getNombre()
            );
        }

        panel.add(cmbProducto);

        JLabel lblCantidad =
                new JLabel("Cantidad:");

        lblCantidad.setBounds(
                330,
                200,
                100,
                25
        );

        panel.add(lblCantidad);

        JTextField txtCantidad =
                new JTextField();

        txtCantidad.setBounds(
                400,
                200,
                100,
                25
        );

        panel.add(txtCantidad);

        JLabel lblPrecio =
                new JLabel("Precio:");

        lblPrecio.setBounds(
                540,
                200,
                100,
                25
        );

        panel.add(lblPrecio);

        JTextField txtPrecio =
                new JTextField();

        txtPrecio.setBounds(
                600,
                200,
                120,
                25
        );

        txtPrecio.setEditable(false);

        panel.add(txtPrecio);

        JButton btnAgregar =
                new JButton("Agregar");

        btnAgregar.setBounds(
                760,
                200,
                120,
                30
        );

        panel.add(btnAgregar);

        /*
         * MOSTRAR PRECIO AL SELECCIONAR PRODUCTO
         */
        cmbProducto.addActionListener(e -> {

            int indice =
                    cmbProducto.getSelectedIndex();

            if (indice >= 0
                    && indice < listaProductos.size()) {

                Producto producto =
                        listaProductos.get(indice);

                txtPrecio.setText(
                        String.valueOf(
                                producto.getPrecio()
                        )
                );
            }
        });

        /*
         * CARGAR PRECIO DEL PRIMER PRODUCTO
         */
        if (!listaProductos.isEmpty()) {

            txtPrecio.setText(
                    String.valueOf(
                            listaProductos
                                    .get(0)
                                    .getPrecio()
                    )
            );
        }

        /*
         * TABLA DETALLE
         */

        DefaultTableModel modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                            "Código",
                            "Producto",
                            "Cantidad",
                            "Precio",
                            "Subtotal"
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

        JTable tabla =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBounds(
                50,
                270,
                830,
                180
        );

        panel.add(scroll);

        /*
         * TOTALES
         */

        JLabel lblSubtotal =
                new JLabel("Subtotal:");

        lblSubtotal.setBounds(
                650,
                480,
                100,
                25
        );

        panel.add(lblSubtotal);

        JLabel subtotal =
                new JLabel("₡0.00");

        subtotal.setBounds(
                760,
                480,
                150,
                25
        );

        panel.add(subtotal);

        JLabel lblImpuesto =
                new JLabel("Impuesto 13%:");

        lblImpuesto.setBounds(
                650,
                510,
                100,
                25
        );

        panel.add(lblImpuesto);

        JLabel impuesto =
                new JLabel("₡0.00");

        impuesto.setBounds(
                760,
                510,
                150,
                25
        );

        panel.add(impuesto);

        JLabel lblTotal =
                new JLabel("TOTAL:");

        lblTotal.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        lblTotal.setBounds(
                650,
                540,
                100,
                25
        );

        panel.add(lblTotal);

        JLabel total =
                new JLabel("₡0.00");

        total.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        total.setBounds(
                760,
                540,
                150,
                25
        );

        panel.add(total);

        /*
         * AGREGAR PRODUCTO
         */
        btnAgregar.addActionListener(e -> {

            if (listaProductos.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No existen productos registrados."
                );

                return;
            }

            if (txtCantidad
                    .getText()
                    .trim()
                    .isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese una cantidad."
                );

                return;
            }

            try {

                int cantidad =
                        Integer.parseInt(
                                txtCantidad
                                        .getText()
                                        .trim()
                        );

                if (cantidad <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "La cantidad debe ser mayor a cero."
                    );

                    return;
                }

                int indice =
                        cmbProducto.getSelectedIndex();

                Producto producto =
                        listaProductos.get(indice);

                /*
                 * VALIDAR INVENTARIO
                 */
                if (cantidad
                        > producto.getCantidadStock()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Stock insuficiente.\n"
                            + "Disponible: "
                            + producto.getCantidadStock()
                    );

                    return;
                }

                /*
                 * EVITAR AGREGAR EL MISMO
                 * PRODUCTO DOS VECES.
                 */
                for (DetalleFactura detalle
                        : detalles) {

                    if (detalle.getCodigoProducto()
                            == producto.getIdProducto()) {

                        JOptionPane.showMessageDialog(
                                this,
                                "El producto ya fue agregado a la factura."
                        );

                        return;
                    }
                }

                DetalleFactura detalle =
                        new DetalleFactura(
                                0,
                                producto.getIdProducto(),
                                producto.getNombre(),
                                cantidad,
                                producto.getPrecio()
                        );

                detalles.add(detalle);

                modeloTabla.addRow(
                        new Object[]{
                            detalle.getCodigoProducto(),
                            detalle.getNombreProducto(),
                            detalle.getCantidad(),
                            detalle.getPrecioUnitario(),
                            detalle.getSubtotal()
                        }
                );

                txtCantidad.setText("");

                /*
                 * ACTUALIZAR TOTALES
                 */
                actualizarTotales(
                        detalles,
                        subtotal,
                        impuesto,
                        total
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "La cantidad debe ser numérica."
                );
            }
        });

        /*
         * BOTÓN GENERAR FACTURA
         */
        JButton btnGenerar =
                new JButton("Generar Factura");

        btnGenerar.setBounds(
                50,
                500,
                150,
                40
        );

        panel.add(btnGenerar);

        /*
         * BOTÓN LIMPIAR
         */
        JButton btnLimpiar =
                new JButton("Limpiar");

        btnLimpiar.setBounds(
                220,
                500,
                120,
                40
        );

        panel.add(btnLimpiar);

        /*
         * GENERAR FACTURA
         */
        btnGenerar.addActionListener(e -> {

            if (listaClientes.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No existen clientes registrados."
                );

                return;
            }

            if (detalles.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Debe agregar al menos un producto."
                );

                return;
            }

            int indiceCliente =
                    cmbCliente.getSelectedIndex();

            Cliente cliente =
                    listaClientes.get(
                            indiceCliente
                    );

            Factura factura =
                    new Factura(
                            0,
                            Date.valueOf(
                                    LocalDate.now()
                            ),
                            cliente.getIdCliente(),
                            cliente.getNombre()
                    );

            factura.setDetalles(
                    new ArrayList<>(
                            detalles
                    )
            );

            int numeroFactura =
                    enviarFactura(
                            factura
                    );

            if (numeroFactura > 0) {

                factura.setNumeroFactura(
                        numeroFactura
                );

                txtFactura.setText(
                        "FAC-" + numeroFactura
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Factura generada correctamente.\n"
                        + "Número de factura: "
                        + numeroFactura
                );

                /*
                 * GENERAR ARCHIVO FÍSICO
                 */
                generarArchivoFactura(
                        factura
                );

                /*
                 * LIMPIAR PARA NUEVA FACTURA
                 */
                detalles.clear();

                modeloTabla.setRowCount(0);

                actualizarTotales(
                        detalles,
                        subtotal,
                        impuesto,
                        total
                );

                /*
                 * VOLVER A CONSULTAR PRODUCTOS
                 * PARA REFLEJAR EL NUEVO STOCK.
                 */
                listaProductos.clear();

                listaProductos.addAll(
                        obtenerProductos()
                );

                cmbProducto.removeAllItems();

                for (Producto producto
                        : listaProductos) {

                    cmbProducto.addItem(
                            producto.getNombre()
                    );
                }
            }
        });

        /*
         * LIMPIAR
         */
        btnLimpiar.addActionListener(e -> {

            detalles.clear();

            modeloTabla.setRowCount(0);

            txtCantidad.setText("");

            txtFactura.setText(
                    "Automático"
            );

            actualizarTotales(
                    detalles,
                    subtotal,
                    impuesto,
                    total
            );
        });

        add(panel);
    }

    /*
     * CALCULAR TOTALES
     */
    private void actualizarTotales(
            ArrayList<DetalleFactura> detalles,
            JLabel subtotal,
            JLabel impuesto,
            JLabel total) {

        double valorSubtotal = 0;

        for (DetalleFactura detalle
                : detalles) {

            valorSubtotal +=
                    detalle.getSubtotal();
        }

        double valorImpuesto =
                valorSubtotal * 0.13;

        double valorTotal =
                valorSubtotal
                + valorImpuesto;

        subtotal.setText(
                String.format(
                        "₡%.2f",
                        valorSubtotal
                )
        );

        impuesto.setText(
                String.format(
                        "₡%.2f",
                        valorImpuesto
                )
        );

        total.setText(
                String.format(
                        "₡%.2f",
                        valorTotal
                )
        );
    }

    /*
     * CONSULTAR CLIENTES
     */
    private ArrayList<Cliente>
            obtenerClientes() {

        ArrayList<Cliente> clientes =
                new ArrayList<>();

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
                    "CONSULTAR_CLIENTES"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            clientes =
                    (ArrayList<Cliente>)
                    entrada.readObject();

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible cargar los clientes."
            );
        }

        return clientes;
    }

    /*
     * CONSULTAR PRODUCTOS
     */
    private ArrayList<Producto>
            obtenerProductos() {

        ArrayList<Producto> productos =
                new ArrayList<>();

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
                    "CONSULTAR_PRODUCTOS"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            productos =
                    (ArrayList<Producto>)
                    entrada.readObject();

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible cargar los productos."
            );
        }

        return productos;
    }

    /*
     * ENVIAR FACTURA AL SERVIDOR
     */
    private int enviarFactura(
            Factura factura) {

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
                    "GENERAR_FACTURA"
            );

            salida.writeObject(
                    factura
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            int numeroFactura =
                    (Integer)
                    entrada.readObject();

            entrada.close();
            salida.close();
            socket.close();

            return numeroFactura;

        } catch (IOException
                | ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible generar la factura."
            );

            return -1;
        }
    }

    /*
     * GENERAR ARCHIVO DE FACTURA
     */
    private void generarArchivoFactura(
            Factura factura) {

        try {

            String nombreArchivo =
                    "FAC-"
                    + factura.getNumeroFactura()
                    + ".txt";

            FileWriter archivo =
                    new FileWriter(
                            nombreArchivo
                    );

            archivo.write(
                    "FIDECOMPRO\n"
            );

            archivo.write(
                    "FACTURA N° FAC-"
                    + factura.getNumeroFactura()
                    + "\n"
            );

            archivo.write(
                    "Fecha: "
                    + factura.getFecha()
                    + "\n"
            );

            archivo.write(
                    "Cliente: "
                    + factura.getNombreCliente()
                    + "\n"
            );

            archivo.write(
                    "----------------------------------------\n"
            );

            archivo.write(
                    "PRODUCTO | CANTIDAD | PRECIO | SUBTOTAL\n"
            );

            archivo.write(
                    "----------------------------------------\n"
            );

            for (DetalleFactura detalle
                    : factura.getDetalles()) {

                archivo.write(
                        detalle.getNombreProducto()
                        + " | "
                        + detalle.getCantidad()
                        + " | "
                        + detalle.getPrecioUnitario()
                        + " | "
                        + detalle.getSubtotal()
                        + "\n"
                );
            }

            archivo.write(
                    "----------------------------------------\n"
            );

            archivo.write(
                    "Subtotal: "
                    + factura.getSubtotal()
                    + "\n"
            );

            archivo.write(
                    "Impuesto 13%: "
                    + factura.getImpuesto()
                    + "\n"
            );

            archivo.write(
                    "TOTAL: "
                    + factura.getTotal()
                    + "\n"
            );

            archivo.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Archivo generado: "
                    + nombreArchivo
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "La factura se guardó, "
                    + "pero no fue posible generar el archivo."
            );
        }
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
            java.util.logging.Logger.getLogger(Facturacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Facturacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Facturacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Facturacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Facturacion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
