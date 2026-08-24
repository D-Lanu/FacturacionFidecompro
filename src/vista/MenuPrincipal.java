
package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class MenuPrincipal extends javax.swing.JFrame {

    public MenuPrincipal() {
        crearInterfaz();
    }


    private void crearInterfaz() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Fidecompro - Menú Principal");
        setSize(1100,650);
        setLocationRelativeTo(null);


        JPanel principal = new JPanel();
        principal.setLayout(null);
        principal.setBackground(Color.WHITE);



        // MENU LATERAL

        JPanel menu = new JPanel();
        menu.setBackground(new Color(5,45,90));
        menu.setBounds(0,0,180,650);
        menu.setLayout(null);



        JLabel logo = new JLabel("FIDECOMPRO");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 16));
        logo.setBounds(20,30,140,30);

        menu.add(logo);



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


        for(String op : opciones){

    JButton btn = new JButton(op);

    btn.setBounds(10,y,160,40);
    btn.setBackground(new Color(5,45,90));
    btn.setForeground(Color.WHITE);
    btn.setFocusPainted(false);


    btn.addActionListener(e -> {

        switch(op){

            case "Clientes":
                new Clientes().setVisible(true);
                break;

            case "Productos":
                new Productos().setVisible(true);
                break;

            case "Facturación":
                new Facturacion().setVisible(true);
                break;

            case "Inventario":
                new Inventario().setVisible(true);
                break;

            case "Reportes":
                new Reportes().setVisible(true);
                break;

            case "Usuarios":
                new Usuarios().setVisible(true);
                break;

        }

    });


    menu.add(btn);

    y += 45;
}



        JButton cerrar = new JButton("Cerrar Sesión");

        cerrar.setBounds(10,570,160,40);

        menu.add(cerrar);


        principal.add(menu);




        // TITULO

        JLabel titulo = new JLabel("INICIO");

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        titulo.setBounds(220,40,200,40);

        principal.add(titulo);




        // TARJETAS

        JPanel tarjetas = new JPanel();

        tarjetas.setLayout(null);
        tarjetas.setBackground(Color.WHITE);
        tarjetas.setBounds(220,100,800,100);



        tarjetas.add(crearTarjeta("Clientes","128",0));
        tarjetas.add(crearTarjeta("Productos","256",200));
        tarjetas.add(crearTarjeta("Facturas","58",400));
        tarjetas.add(crearTarjeta("Ingresos","₡1,250,000",600));



        principal.add(tarjetas);




        // TABLA

        String datos[][] = {

            {"FAC-00058","25/05/2024","Maria Gonzalez","₡125000","Pagada"},
            {"FAC-00057","24/05/2024","Ferreteria El Martillo","₡320000","Pagada"},
            {"FAC-00056","23/05/2024","Distribuidora CR","₡85500","Pendiente"}

        };


        String columnas[] = {

            "Número",
            "Fecha",
            "Cliente",
            "Total",
            "Estado"

        };



        JTable tabla = new JTable(datos,columnas);


        JScrollPane scroll = new JScrollPane(tabla);


        scroll.setBounds(220,250,800,250);


        principal.add(scroll);



        add(principal);

    }




    private JPanel crearTarjeta(String nombre,String valor,int x){


        JPanel panel = new JPanel();


        panel.setLayout(null);

        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));


        panel.setBounds(x,0,180,90);




        JLabel titulo = new JLabel(nombre);

        titulo.setBounds(20,15,150,20);




        JLabel dato = new JLabel(valor);

        dato.setFont(new Font("Arial",Font.BOLD,18));

        dato.setBounds(20,45,150,25);




        panel.add(titulo);

        panel.add(dato);



        return panel;

    }





    public static void main(String args[]) {


        MenuPrincipal ventana = new MenuPrincipal();

        ventana.setVisible(true);


    }

}