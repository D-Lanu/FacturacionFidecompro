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

public class Inventario extends javax.swing.JFrame {

    public Inventario() {
        crearInterfaz();
    }

    private void crearInterfaz() {

        setTitle("Fidecompro - Inventario");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(
                javax.swing.JFrame.DISPOSE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // TÍTULO
        JLabel titulo = new JLabel("CONSULTA DE INVENTARIO");
        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );
        titulo.setBounds(280, 25, 350, 40);
        panel.add(titulo);

        /*
         * TABLA DE INVENTARIO
         */
        DefaultTableModel modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                            "Código",
                            "Producto",
                            "Categoría",
                            "Cantidad",
                            "Estado"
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

        JTable tablaInventario =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(
                        tablaInventario
                );

        scroll.setBounds(
                50,
                100,
                790,
                300
        );

        panel.add(scroll);

        /*
         * BOTÓN ACTUALIZAR
         */
        JButton btnActualizar =
                new JButton("Actualizar");

        btnActualizar.setBounds(
                380,
                430,
                130,
                35
        );

        panel.add(btnActualizar);

        btnActualizar.addActionListener(
                e -> {

            cargarInventario(
                    modeloTabla
            );
        });

        add(panel);

        /*
         * Cargar inventario al abrir
         * la ventana.
         */
        cargarInventario(
                modeloTabla
        );
    }

    /*
     * CONSULTAR PRODUCTOS Y MOSTRAR
     * DISPONIBILIDAD EN INVENTARIO
     */
    private void cargarInventario(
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

            /*
             * Reutilizamos la misma operación
             * que utiliza Productos.java.
             */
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

            /*
             * Limpiar la tabla antes de
             * cargar los datos nuevamente.
             */
            modeloTabla.setRowCount(0);

            for (Producto producto : productos) {

                String estado;

                /*
                 * Determinar estado según
                 * la cantidad disponible.
                 */
                if (producto.getCantidadStock() == 0) {

                    estado = "Sin stock";

                } else if (
                        producto.getCantidadStock() <= 5) {

                    estado = "Stock bajo";

                } else {

                    estado = "Disponible";
                }

                modeloTabla.addRow(
                        new Object[]{
                            producto.getIdProducto(),
                            producto.getNombre(),
                            producto.getCategoria(),
                            producto.getCantidadStock(),
                            estado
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
                    "No fue posible consultar el inventario.\n"
                    + "Verifique que el servidor esté iniciado."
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
            java.util.logging.Logger.getLogger(Inventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Inventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Inventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Inventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Inventario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
