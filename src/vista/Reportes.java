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
import modelo.Factura;

public class Reportes extends javax.swing.JFrame {

    public Reportes() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Reportes");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(
                javax.swing.JFrame.DISPOSE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo =
                new JLabel("REPORTE DE VENTAS");

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titulo.setBounds(
                340,
                20,
                300,
                40
        );

        panel.add(titulo);

        /*
         * TARJETAS DE RESUMEN
         */
        JPanel tarjetaClientes =
                crearTarjeta(
                        "Clientes",
                        "0",
                        80,
                        80
                );

        JPanel tarjetaProductos =
                crearTarjeta(
                        "Productos",
                        "0",
                        280,
                        80
                );

        JPanel tarjetaFacturas =
                crearTarjeta(
                        "Facturas",
                        "0",
                        480,
                        80
                );

        JPanel tarjetaIngresos =
                crearTarjeta(
                        "Ingresos",
                        "₡0.00",
                        680,
                        80
                );

        panel.add(tarjetaClientes);
        panel.add(tarjetaProductos);
        panel.add(tarjetaFacturas);
        panel.add(tarjetaIngresos);

        /*
         * Obtener las etiquetas donde
         * mostraremos los valores.
         */
        JLabel lblCantidadClientes =
                (JLabel) tarjetaClientes
                        .getComponent(1);

        JLabel lblCantidadProductos =
                (JLabel) tarjetaProductos
                        .getComponent(1);

        JLabel lblCantidadFacturas =
                (JLabel) tarjetaFacturas
                        .getComponent(1);

        JLabel lblIngresos =
                (JLabel) tarjetaIngresos
                        .getComponent(1);

        /*
         * HISTORIAL DE VENTAS
         */
        JLabel subtitulo =
                new JLabel(
                        "Historial de Ventas"
                );

        subtitulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        subtitulo.setBounds(
                50,
                220,
                250,
                30
        );

        panel.add(subtitulo);

        /*
         * TABLA
         */
        DefaultTableModel modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                            "Número",
                            "Fecha",
                            "Cliente",
                            "Subtotal",
                            "Impuesto",
                            "Total"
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
                new JTable(
                        modeloTabla
                );

        JScrollPane scroll =
                new JScrollPane(
                        tabla
                );

        scroll.setBounds(
                50,
                270,
                840,
                220
        );

        panel.add(scroll);

        /*
         * BOTÓN ACTUALIZAR
         */
        JButton btnActualizar =
                new JButton(
                        "Actualizar"
                );

        btnActualizar.setBounds(
                380,
                520,
                150,
                35
        );

        panel.add(btnActualizar);

        btnActualizar.addActionListener(
                e -> {

            cargarReporte(
                    modeloTabla,
                    lblCantidadClientes,
                    lblCantidadProductos,
                    lblCantidadFacturas,
                    lblIngresos
            );
        });

        add(panel);

        /*
         * Cargar datos al abrir.
         */
        cargarReporte(
                modeloTabla,
                lblCantidadClientes,
                lblCantidadProductos,
                lblCantidadFacturas,
                lblIngresos
        );
    }

    private void cargarReporte(
            DefaultTableModel modeloTabla,
            JLabel lblCantidadClientes,
            JLabel lblCantidadProductos,
            JLabel lblCantidadFacturas,
            JLabel lblIngresos) {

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
                    "CONSULTAR_REPORTE"
            );

            salida.flush();

            ObjectInputStream entrada =
                    new ObjectInputStream(
                            socket.getInputStream()
                    );

            int cantidadClientes =
                    (Integer)
                    entrada.readObject();

            int cantidadProductos =
                    (Integer)
                    entrada.readObject();

            int cantidadFacturas =
                    (Integer)
                    entrada.readObject();

            double ingresos =
                    (Double)
                    entrada.readObject();

            ArrayList<Factura> facturas =
                    (ArrayList<Factura>)
                    entrada.readObject();

            lblCantidadClientes.setText(
                    String.valueOf(
                            cantidadClientes
                    )
            );

            lblCantidadProductos.setText(
                    String.valueOf(
                            cantidadProductos
                    )
            );

            lblCantidadFacturas.setText(
                    String.valueOf(
                            cantidadFacturas
                    )
            );

            lblIngresos.setText(
                    String.format(
                            "₡%.2f",
                            ingresos
                    )
            );

            modeloTabla.setRowCount(0);

            for (Factura factura : facturas) {

                modeloTabla.addRow(
                        new Object[]{
                            "FAC-"
                            + factura.getNumeroFactura(),

                            factura.getFecha(),

                            factura.getNombreCliente(),

                            String.format(
                                    "₡%.2f",
                                    factura.getSubtotal()
                            ),

                            String.format(
                                    "₡%.2f",
                                    factura.getImpuesto()
                            ),

                            String.format(
                                    "₡%.2f",
                                    factura.getTotal()
                            )
                        }
                );
            }

            entrada.close();
            salida.close();
            socket.close();

        } catch (IOException
                | ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No fue posible cargar el reporte.\n"
                    + "Verifique que el servidor esté iniciado."
            );
        }
    }

    private JPanel crearTarjeta(
            String nombre,
            String valor,
            int x,
            int y) {

        JPanel panel =
                new JPanel();

        panel.setLayout(null);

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
                150,
                90
        );

        JLabel titulo =
                new JLabel(
                        nombre
                );

        titulo.setBounds(
                20,
                15,
                120,
                20
        );

        panel.add(titulo);

        JLabel dato =
                new JLabel(
                        valor
                );

        dato.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        dato.setBounds(
                20,
                45,
                120,
                25
        );

        panel.add(dato);

        return panel;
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
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Reportes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
